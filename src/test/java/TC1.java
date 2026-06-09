import org.testng.Assert;
import org.testng.annotations.*;

public class TC1 {
    @BeforeSuite
    void Beforesuite(){
        System.out.println("This  @BeforeSuite will execute  before all Test  method ...");
    }
    @AfterSuite
    void Aftersuite(){
        System.out.println("This  @AfterSuite will execute  before all Test  method ...");
    }



    @BeforeClass
    void Beforeclass(){
        System.out.println("This @Beforeclass will execute  before all Test  method ...");
    }

    @AfterClass
    void Afterclass(){
        System.out.println("This @Afterclass will execute  before all Test  method ...");
    }
    @BeforeMethod
    void BeforeMethod(){
        System.out.println("This @BeforeMethod will execute  before every Test  method ...");
    }

    @AfterMethod
    void AfterMethod(){
        System.out.println("This  @AfterMethod will execute  after every Test  method ...");
    }

    @BeforeTest
    void BeforeTest(){
        System.out.println("This @BeforeTest will execute  before all Test  method ...");
    }

    @AfterTest
    void AfterTest(){
        System.out.println("This @AfterTest will execute  after all Test  method ...");
    }
    @Test ()
    void Test1(){

        System.out.println("This is test1 method ...");
    }
    @Test( dependsOnMethods = {"Test1"}, alwaysRun = true)
    void Test2(){
        System.out.println("This is test2 method ...");
    }
    @Test
    void Test3(){
        System.out.println("This is test3 method ...");
    }
    @Test
    void Test4(){
        System.out.println("This is test4 method ...");
    }
}


