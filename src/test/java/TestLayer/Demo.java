package TestLayer;

import org.BaseLayer.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Demo extends TestBase {

public Demo(){
    super();
}
    @BeforeClass()
    public void setup() {
        intialization();
    }
        @Test
        public void verifyGmailTitle()
        {
            driver.get("https://www.gmail.com");
            Assert.assertEquals("Gmail", driver.getTitle());
        }

        @Test
        public void verifyFacebookTitle()
        {
            driver.get("https://www.facebook.com");
            Assert.assertEquals("https://www.facebook.com/",
                    driver.getCurrentUrl());
        }

    }
