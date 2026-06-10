package lr8;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class XMLParser {
    private static final String FILE_PATH = "java/JavaLab/src/lr8/birthdays.xml";

    public static void main(String[] args) {
        try {
            Document doc = readDocument(FILE_PATH);
            doc.getDocumentElement().normalize();

            printAll(doc, "Исходный список дней рождения");

            // 2. запись новой записи в XML
            addBirthdayIfAbsent(doc, "Пётр Кузнецов", "07.03", "2001");
            saveDocument(doc, FILE_PATH);
            printAll(doc, "После добавления");

            // 3. поиск по дате или году
            System.out.println("\nРодившиеся 15.05:");
            find(doc, "15.05", null).forEach(XMLParser::printBirthday);

            System.out.println("\nРодившиеся в 1995 году:");
            find(doc, null, "1995").forEach(XMLParser::printBirthday);

            // 4. удаление записи по имени
            if (deleteByName(doc, "Иван Сидоров")) {
                saveDocument(doc, FILE_PATH);
                System.out.println("\nЗапись удалена из XML-файла.");
            }
            printAll(doc, "После удаления");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Document readDocument(String path) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.parse(new File(path));
    }

    private static List<Element> getBirthdays(Document doc) {
        NodeList nodes = doc.getElementsByTagName("birthday");
        List<Element> list = new ArrayList<>();
        for (int i = 0; i < nodes.getLength(); i++) {
            Node node = nodes.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                list.add((Element) node);
            }
        }
        return list;
    }

    private static String field(Element el, String tag) {
        return el.getElementsByTagName(tag).item(0).getTextContent();
    }

    private static void printAll(Document doc, String title) {
        System.out.println("\n" + title);
        System.out.println("Корневой элемент: " + doc.getDocumentElement().getNodeName());
        getBirthdays(doc).forEach(XMLParser::printBirthday);
    }

    private static void printBirthday(Element el) {
        System.out.println("Имя: " + field(el, "name")
                + ", дата: " + field(el, "date")
                + ", год: " + field(el, "year"));
    }

    // поиск по дате и/или году (null — критерий не учитывается)
    private static List<Element> find(Document doc, String date, String year) {
        return getBirthdays(doc).stream()
                .filter(b -> date == null || date.equals(field(b, "date")))
                .filter(b -> year == null || year.equals(field(b, "year")))
                .collect(Collectors.toList());
    }

    private static void addBirthdayIfAbsent(Document doc, String name, String date, String year) {
        boolean exists = getBirthdays(doc).stream()
                .anyMatch(b -> name.equalsIgnoreCase(field(b, "name")));
        if (exists) {
            return;
        }
        Element birthday = doc.createElement("birthday");
        appendChild(doc, birthday, "name", name);
        appendChild(doc, birthday, "date", date);
        appendChild(doc, birthday, "year", year);
        doc.getDocumentElement().appendChild(birthday);
    }

    private static void appendChild(Document doc, Element parent, String tag, String value) {
        Element el = doc.createElement(tag);
        el.appendChild(doc.createTextNode(value));
        parent.appendChild(el);
    }

    private static boolean deleteByName(Document doc, String name) {
        for (Element b : getBirthdays(doc)) {
            if (name.equalsIgnoreCase(field(b, "name"))) {
                b.getParentNode().removeChild(b);
                return true;
            }
        }
        return false;
    }

    private static void saveDocument(Document doc, String path) throws Exception {
        doc.setXmlStandalone(true);
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(OutputKeys.STANDALONE, "yes");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.transform(new DOMSource(doc), new StreamResult(new File(path)));
    }
}
