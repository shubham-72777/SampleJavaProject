package TestLayer;

import org.BaseLayer.TestBase;
import org.pageLayer.LoginPage;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginPageTest extends TestBase {

    public LoginPageTest() {
        super();
    }

    @BeforeClass()
    public void setup() {
        intialization();
    }

    @Test()
    public void validateLoginFunctionality() {
        LoginPage lp = new LoginPage(driver);
        lp.LoginFunctionality(
                prop.getProperty("uname"),
                prop.getProperty("passwd"));
    }


    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
