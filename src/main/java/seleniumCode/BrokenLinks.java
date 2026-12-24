package main.java.seleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class BrokenLinks {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total Links:" + links.size());

        for (WebElement link : links) {
            String url = link.getAttribute("href");
            try {
                if (url == null | url.isEmpty() | url.startsWith("javascript")) {
                    continue;
                }
                HttpURLConnection con = (HttpURLConnection) (new URL(url).openConnection());
                con.setRequestMethod("HEAD");
                con.connect();
                int responseCode = con.getResponseCode();
                if (responseCode >= 400) {
                    System.out.println("Broken Link:" + url);
                } else {
                    System.out.println("Valid Links:" + url);
                }

            } catch (Exception e) {
                System.out.println("Error:" + url + "Exception:" + e.getMessage());
            }
        }
        driver.close();
    }
}
