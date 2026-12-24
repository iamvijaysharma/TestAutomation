package main.java.seleniumCode;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class SwitchToWindow {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        //Using index value
        Set<String> handles = driver.getWindowHandles();
        List<String> list = new ArrayList<>(handles);
        driver.switchTo().window(list.get(4));
        //Using page titles
        for (String hand : driver.getWindowHandles()) {
            driver.switchTo().window(hand);
            if (driver.getTitle().contains("Target Page")) {
                driver.close();
            }
        }
    }
}
