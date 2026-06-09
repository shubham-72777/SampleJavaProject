package org.pageLayer;

import org.BaseLayer.TestBase;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends TestBase {
    @FindBy(name="username")
    WebElement username;
    @FindBy(name="password")
    WebElement password;
    @FindBy(id="submit")
    WebElement clickOnSubmit;

     public LoginPage(WebDriver driver){
         PageFactory.initElements(driver,this);
     }
    public void LoginFunctionality(String uname ,String passwd) {

        username.sendKeys(uname);
        password.sendKeys(passwd);
        clickOnSubmit.click();


    }

}


