package lr8;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.FileWriter;

public class JsonCreator {
    private static final String FILE_PATH = "java/JavaLab/src/lr8/birthdays.json";

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        JSONObject root = new JSONObject();
        JSONArray birthdays = new JSONArray();

        birthdays.add(makeBirthday("Анна Петрова", "15.05", "1998"));
        birthdays.add(makeBirthday("Иван Сидоров", "23.11", "1995"));
        birthdays.add(makeBirthday("Мария Иванова", "15.05", "2000"));

        root.put("birthdays", birthdays);

        try (FileWriter file = new FileWriter(FILE_PATH)) {
            file.write(root.toJSONString());
            System.out.println("JSON-файл с днями рождения создан: " + FILE_PATH);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private static JSONObject makeBirthday(String name, String date, String year) {
        JSONObject b = new JSONObject();
        b.put("name", name);
        b.put("date", date);
        b.put("year", year);
        return b;
    }
}
