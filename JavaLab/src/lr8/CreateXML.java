package lr8;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class CreateXML {
    private static final String FILE_PATH = "java/JavaLab/src/lr8/birthdays.xml";

    public static void main(String[] args) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            Element root = doc.createElement("birthdays");
            doc.appendChild(root);

            addBirthday(doc, root, "Анна Петрова", "15.05", "1998");
            addBirthday(doc, root, "Иван Сидоров", "23.11", "1995");
            addBirthday(doc, root, "Мария Иванова", "15.05", "2000");

            doc.setXmlStandalone(true);

            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.STANDALONE, "yes");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.transform(new DOMSource(doc), new StreamResult(new File(FILE_PATH)));

            System.out.println("XML-файл с днями рождения создан: " + FILE_PATH);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void addBirthday(Document doc, Element root, String name, String date, String year) {
        Element birthday = doc.createElement("birthday");
        root.appendChild(birthday);

        Element nameEl = doc.createElement("name");
        nameEl.appendChild(doc.createTextNode(name));
        birthday.appendChild(nameEl);

        Element dateEl = doc.createElement("date");
        dateEl.appendChild(doc.createTextNode(date));
        birthday.appendChild(dateEl);

        Element yearEl = doc.createElement("year");
        yearEl.appendChild(doc.createTextNode(year));
        birthday.appendChild(yearEl);
    }
}
