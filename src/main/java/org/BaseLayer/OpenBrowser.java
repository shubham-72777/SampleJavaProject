package org.BaseLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class OpenBrowser {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Register.html");
        driver.manage().window().maximize();
WebElement FirstElement = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
WebElement LastName = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
    FirstElement.sendKeys("Shubham");
        LastName.sendKeys("Gawade");
    Thread.sleep(5000);
        WebElement SKills = driver.findElement(By.xpath("//*/select[@id='Skills']"));

        Select select = new Select(SKills);
        WebElement selectedOption =
                select.getFirstSelectedOption();

        System.out.println(selectedOption.getText());
        select.selectByVisibleText("Java");
        List<WebElement> options = select.getOptions();

        for(WebElement option : options)

        {
            System.out.println(option.getText());
        }
WebElement Address=driver.findElement(By.xpath("//textarea[@ng-model='Adress']"));
Address.sendKeys("Pune, Maharashtra");//        WebElement skills =
//                driver.findElement(By.id("Skills"));
//
//        Select select = new Select(skills);
//
//        List<WebElement> options = select.getOptions();
//
//        for(WebElement option : options)
//        {
//            System.out.println(option.getText());
//        }
//        for (WebElement skill :SKills) {
//            System.out.println(skill.getText());
//
//        }
    }
}
