package lr8;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Iterator;
import java.util.stream.Stream;

public class JsonParser {
    private static final String FILE_PATH = "java/JavaLab/src/lr8/birthdays.json";

    public static void main(String[] args) {
        try {
            JSONObject root = readJson(FILE_PATH);
            JSONArray birthdays = (JSONArray) root.get("birthdays");

            printAll(birthdays, "Исходный список дней рождения");

            // 2. поиск по дате
            System.out.println("\nРодившиеся 15.05:");
            findByDate(birthdays, "15.05");

            // 3. добавление новой записи в массив
            addBirthday(birthdays, "Пётр Кузнецов", "07.03", "2001");

            // 4. удаление записи по имени
            deleteByName(birthdays, "Иван Сидоров");

            writeJson(root, FILE_PATH);
            printAll(birthdays, "После изменений");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static JSONObject readJson(String path) throws Exception {
        try (FileReader reader = new FileReader(path)) {
            return (JSONObject) new JSONParser().parse(reader);
        }
    }

    private static void writeJson(JSONObject root, String path) throws Exception {
        try (FileWriter file = new FileWriter(path)) {
            file.write(root.toJSONString());
        }
    }

    private static void printAll(JSONArray birthdays, String title) {
        System.out.println("\n" + title + ":");
        for (Object o : birthdays) {
            printBirthday((JSONObject) o);
        }
    }

    private static void printBirthday(JSONObject b) {
        System.out.println("Имя: " + b.get("name")
                + ", дата: " + b.get("date")
                + ", год: " + b.get("year"));
    }

    @SuppressWarnings("unchecked")
    private static void findByDate(JSONArray birthdays, String date) {
        Stream<JSONObject> stream = birthdays.stream();
        stream.filter(b -> date.equals(b.get("date")))
                .forEach(JsonParser::printBirthday);
    }

    @SuppressWarnings("unchecked")
    private static void addBirthday(JSONArray birthdays, String name, String date, String year) {
        JSONObject b = new JSONObject();
        b.put("name", name);
        b.put("date", date);
        b.put("year", year);
        birthdays.add(b);
    }

    private static void deleteByName(JSONArray birthdays, String name) {
        Iterator<?> it = birthdays.iterator();
        while (it.hasNext()) {
            JSONObject b = (JSONObject) it.next();
            if (name.equals(b.get("name"))) {
                it.remove();
            }
        }
    }
}
