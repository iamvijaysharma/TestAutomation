package main.java.seleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class UploadFile {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://omayo.blogspot.com/");
        driver.findElement(By.xpath("//div[@class='post hentry uncustomized-post-template' and @itemprop='blogPost']")).click();
        Actions a= new Actions(driver);
        for (int i = 0; i < 3; i++) {
            a.sendKeys(Keys.PAGE_DOWN).build().perform();
            Thread.sleep(3000);
        }
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

       WebElement ele =driver.findElement(By.xpath("//input[@id='uploadfile']"));
        ele.sendKeys("D:\\Practice file.txt");
    }
}
