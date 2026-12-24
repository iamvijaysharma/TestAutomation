package main.java.seleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Set;

public class MultiWindows {
    public static void main(String[] args) {
        WebDriver driver  = new ChromeDriver();
        driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
        driver.manage().window().maximize();
        for(int i=0;i<4;i++) {
            driver.findElement(By.xpath("//button[@class='whButtons' and @id='newWindowsBtn']")).click();
        }
        String mainWin=driver.getWindowHandle();
        Set<String>allwin =driver.getWindowHandles();
        ArrayList<String>win=new ArrayList<>();
        if(win.size()>3){
            driver.switchTo().window(win.get(2));
        }
        /*for(String win:allwin){
            driver.switchTo().window(win);
            System.out.println(driver.getTitle());

        }*/
        driver.switchTo().window(mainWin);
    }

}
