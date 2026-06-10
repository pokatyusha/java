package lr8;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class CreateExcel {
    public static void main(String[] args) throws IOException {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Дни рождения");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Имя");
        header.createCell(1).setCellValue("Дата");
        header.createCell(2).setCellValue("Год");

        addRow(sheet, 1, "Анна Петрова", "15.05", "1998");
        addRow(sheet, 2, "Иван Сидоров", "23.11", "1995");
        addRow(sheet, 3, "Мария Иванова", "15.05", "2000");

        String filePath = "java/JavaLab/src/lr8/birthdays.xlsx";
        try (FileOutputStream out = new FileOutputStream(filePath)) {
            workbook.write(out);
        }
        workbook.close();

        System.out.println("Данные записаны в файл: " + filePath);
    }

    private static void addRow(XSSFSheet sheet, int rowNum, String name, String date, String year) {
        Row row = sheet.createRow(rowNum);
        row.createCell(0).setCellValue(name);
        row.createCell(1).setCellValue(date);
        row.createCell(2).setCellValue(year);
    }
}
