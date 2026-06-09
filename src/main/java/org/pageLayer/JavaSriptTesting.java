package org.pageLayer;

import org.BaseLayer.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaSriptTesting extends TestBase {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir") +"//drivers//chromedriver//chromedriver.exe");
        WebDriver driver = new ChromeDriver();

//        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Thread.sleep(4000);

        WebElement wb=driver.findElement(By.xpath("//form//button[@type='submit']"));

        JavascriptExecutor js =(JavascriptExecutor)driver;

        js.executeScript("arguments[0].click();", wb);


    } }
