package main.java.seleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class SauceDemoAutomation {
    public static WebDriver driver=new EdgeDriver();
    public static String id="";
    public static void main(String[] args) {
        webDriver();
        System.out.println(driver.getTitle());
        sendKeys(By.xpath("//input[@id='user-name']"),"standard_user");
        sendKeys(By.xpath("//input[@id='password']"),"secret_sauce");
        click(By.xpath("//input[@id='login-button']"));
        click(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']"));
        click(By.xpath("//div[text()='Sauce Labs Backpack']"));
        String item=driver.getTitle();
        click(By.xpath("//a[@class='shopping_cart_link']"));
        String cart=driver.getTitle();
        Assert.assertEquals(item,cart);
        click(By.xpath("//button[@id='checkout']"));
        sendKeys(By.xpath("//input[@id='first-name']"),"user");
        sendKeys(By.xpath("//input[@id='last-name']"),"demo");
        sendKeys(By.xpath("//input[@id='postal-code']"),"123456");
        click(By.xpath("//input[@id='continue']"));
        id=text(By.xpath("//div[@data-test='payment-info-value']"));
        System.out.println(id);
        driver.quit();
    }
    public static void sendKeys(By by,String value){
        WebElement element=driver.findElement(by);
        element.sendKeys(value);
    }
    public static void webDriver(){
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }
    public static void click(By by){

        driver.findElement(by).click();
    }
    public static String text(By by){

        driver.findElement(by).getText();
        return id;
    }
}
