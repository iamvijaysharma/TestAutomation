package main.java.seleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class Locaters {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("");
        WebElement userInput=driver.findElement(By.xpath(""));
        WebElement label = driver.findElement(with(By.tagName("label")).above(userInput));
        WebElement l2=driver.findElement(with(By.tagName("label")).below(userInput));
        WebElement l3=driver.findElement(with(By.tagName("")).toLeftOf(By.tagName("")));
        String res=label.getText();
    }
}
