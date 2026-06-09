import org.testng.annotations.Test;

public class firstClass {
    @Test
    void setup() {
        System.out.println("This is testNG Setup");
    }

    @Test(priority = 2)
    void login() {
        System.out.println("This is testNG login Method");
    }

    @Test(priority = -3)
    void tearDown() {
        System.out.println("This is testNG closing Method");
    }
}
