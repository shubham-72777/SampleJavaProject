package listener;

import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.xml.XmlSuite;

import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

public class CustomReportListener implements IReporter {

    @Override
    public void generateReport(List<XmlSuite> xmlSuites,
                               List<ISuite> suites,
                               String outputDirectory) {

        try {
            TimeZone ist = TimeZone.getTimeZone("Asia/Kolkata");
            SimpleDateFormat sdf =
                    new SimpleDateFormat("dd MMM yyyy HH:mm:ss z");
            sdf.setTimeZone(ist);

            String time = sdf.format(new Date());

            FileWriter writer =
                    new FileWriter(outputDirectory + "/execution-time.html");

            writer.write("<html><body>");
            writer.write("<h2>Test Execution Time</h2>");
            writer.write("<p><b>Executed On:</b> " + time + "</p>");
            writer.write("</body></html>");

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
