import org.testng.annotations.Test;

public class secondTestCase {
    @Test
    void setupsecond() {
        System.out.println("This is testNG SetupSecond");
    }

    @Test(priority = 2)
    void loginsecond() {
        System.out.println("This is testNG loginsecond Method");
    }

    @Test(priority = -3)
    void tearDownSecond() {
        System.out.println("This is testNG tearDownSecond closing Method");
        System.out.println(java.time.ZonedDateTime.now());
    }}
