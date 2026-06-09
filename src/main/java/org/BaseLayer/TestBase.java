package org.BaseLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class TestBase {

    public static WebDriver driver;
    public static Properties prop;

    public TestBase() {
//    {1️⃣ Test class start
//        2️⃣ TestBase constructor call
//        3️⃣ config.properties load
//        4️⃣ intiliazation() call
//        5️⃣ Browser launch
//        6️⃣ Page classes ka use
//        Operation on Browser in Selenium Web Driver.
//
//        1. Launch the browser,
//            2. Navigate to particular web page,/ specified URL
//        3. Close focused Browser
//        4. Close all Browsers that opened by WebDriver during execution
//        5. Navigate from one URL to another
//        6. Navigate back to previous URL
//        7. Navigate forward
//        8. Refresh the Browser
//        9. Maximize the Browser
//

//        WebDriver driver =new chromeDriver();

        prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("C:\\Users\\LENOVO\\IdeaProjects\\SampleJavaProject\\src\\main\\java\\org\\ConfigLayer\\config.properties");

            prop.load(fis);

        } catch (FileNotFoundException e) {
//    throw new RuntimeException(e);
            e.printStackTrace();
        } catch (IOException e) {
//    throw new RuntimeException(e);
            e.printStackTrace();
        }


    }

    public static void intialization() {
        ChromeOptions options = new ChromeOptions();
// Notifications
        options.addArguments("--disable-notifications");
// Mic + Camera
        options.addArguments("--use-fake-ui-for-media-stream");
// Location
        options.addArguments("--disable-geolocation");
// Incognito (optional but powerful)
//        options.addArguments("--incognito");
// Disable password manager
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        driver = new ChromeDriver(options);
//--------------------------------------------------

        String Browsername = prop.getProperty("browser");

        if (Browsername.equals("chrome")) {
            System.setProperty("webdriver.chrome.driver",
                    System.getProperty("user.dir") +"/drivers/chromedriver/chromedriver.exe");
            driver = new ChromeDriver();


        } else if (Browsername.equals("edge")) {

            System.setProperty("webdriver.edge.driver",
                    System.getProperty("user.dir") + "/drivers/edgedriver.exe");
            driver = new EdgeDriver();


        } else if (Browsername.equals("opera")) {
            System.setProperty("webdriver.opera.driver", System.getProperty("user.dir") + "/drivers/Operadriver.exe");
//                    driver= new OperaDriver();
        }


        //    ✅ Get url
        driver.get(prop.getProperty("url"));
        //    ✅ Maximize browser
        driver.manage().window().maximize();
        //    ✅ Delete all cookies
        driver.manage().deleteAllCookies();
        //    ✅ Implicit wait time out
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        //    ✅ Page load time out
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));


    }

    public void waitForVisibility(By locator) {
        WebDriverWait wait =
                new WebDriverWait(TestBase.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


}

