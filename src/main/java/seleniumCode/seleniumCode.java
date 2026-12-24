package main.java.seleniumCode;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class seleniumCode {

    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        driver.close();

        //Drop Down

        WebElement ele1 = driver.findElement(By.id(""));
        Select sel = new Select(ele1);
        sel.selectByIndex(1);
        sel.selectByVisibleText("Pune");
        sel.selectByValue("Automation");

        //Multiple window Handles

        String mainWin = driver.getWindowHandle();
        Set<String> allWin = driver.getWindowHandles();
        for (String win : allWin) {
            driver.switchTo().window(win);
            System.out.println(driver.getTitle());
        }
        driver.switchTo().window(mainWin);


        //implicite wait

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //        Explicit wait

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("")));
        WebElement ele2 = wait.until(ExpectedConditions.elementToBeClickable(By.id("")));

        //Take screenShot

        File srcfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcfile,new File("s;s"));

    }

}

