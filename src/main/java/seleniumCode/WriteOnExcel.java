package main.java.seleniumCode;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteOnExcel {
    public static void main(String[] args) throws IOException {
        XSSFWorkbook wb= new XSSFWorkbook();
        XSSFSheet sheet = wb.createSheet();
        sheet.createRow(0);
        sheet.createRow(1);
        sheet.getRow(0).createCell(0).setCellValue("Name");
        sheet.getRow(0).createCell(1).setCellValue("City");

        sheet.getRow(1).createCell(0).setCellValue("Kuku");
        sheet.getRow(1).createCell(1).setCellValue("Dubai");
        File file =new File("C:\\Users\\vijay\\Downloads\\excel\\Demo1.xlsx");
        FileOutputStream fos=new FileOutputStream(file);
        wb.write(fos);
        System.out.println("Created");

    }
}
