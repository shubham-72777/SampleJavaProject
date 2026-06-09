import org.testng.annotations.*;

public class TC22 {

    @BeforeClass
    void Beforeclass(){
        System.out.println("This @Beforeclass TC22 will execute  before all Test  method ...");
    }

    @AfterClass
    void Afterclass(){
        System.out.println("This @Afterclass TC22 will execute  before all Test  method ...");
    }

    @BeforeMethod
    void BeforeMethod(){
        System.out.println("This @BeforeMethod TC22 will execute  before every Test  method ...");
    }

    @AfterMethod
    void AfterMethod(){
        System.out.println("This  @AfterMethod TC22 will execute  after every Test  method ...");
    }
    @Test
    void Test5(){
        System.out.println("This is test5 method ...");
    }
    @Test
    void Test6(){
        System.out.println("This is test6 method ...");
    }
    @Test
    void Test7(){
        System.out.println("This is test7 method ...");
    }
    @Test
    void Test8(){
        System.out.println("This is test8 method ...");
    }}
