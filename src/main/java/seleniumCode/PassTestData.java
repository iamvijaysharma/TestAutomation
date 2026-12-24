package main.java.seleniumCode;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class PassTestData {
    public static void main(String[] args) throws IOException {
        configReader();
    }
    public static void configReader() throws IOException {
        FileInputStream fis=new FileInputStream("path of file");
        Properties prop=new Properties();
        prop.load(fis);
        System.out.println(prop.getProperty("Key"));
    }
    public static void excelReader() throws IOException {
        File src=new File("");
        FileInputStream fis=new FileInputStream(src);
        Workbook book=new XSSFWorkbook(fis);
        Sheet sheet=book.getSheet("");
        Row r=sheet.getRow(1);
        Cell c=r.getCell(1);
        System.out.println(c.getStringCellValue());
    }
    public static void dbConnection() throws SQLException {
        Connection con= DriverManager.getConnection("","root","password");
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("Select username,password From User");
        while(rs.next()){
            System.out.println(rs.getString("Username"));
        }
    }
    public static void jsonReader() throws IOException, ParseException {
        JSONParser parser = new JSONParser();
        Object obj = parser.parse(new FileReader("filePath"));
        JSONObject jsonObject = (JSONObject) obj;
        System.out.println(jsonObject.get("username"));


    }


}
