package main.java;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class PracticeCode {
    public PracticeCode() throws IOException {
    }

    public static void main(String[] args) throws IOException {
        arrayCode();
    }

    public static void arrayCode() throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("")));
        List<WebElement> links = driver.findElements(By.tagName("a"));
        try {
            for (WebElement link : links) {
                String url = link.getAttribute("href");
                HttpURLConnection con = (HttpURLConnection) new URL(url).openConnection();
                con.setRequestMethod("HEAD");
                con.connect();
                int response = con.getResponseCode();
                if (response >= 400) {
                    System.out.println("Broken links:" + link);
                } else {
                    System.out.println("Valid links:" + link);
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        File scr = new File("");
        FileInputStream fis = new FileInputStream(scr);
        Workbook book = new XSSFWorkbook(fis);
        Sheet sheet = book.getSheet("data");
        Row r = sheet.getRow(1);
        Cell c = r.getCell(1);
        System.out.println(c.getStringCellValue());

    }
}

