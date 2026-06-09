package listener;

import org.testng.IExecutionListener;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class TestNGReportListener implements IExecutionListener {

        @Override
        public void onExecutionStart() {

            // ✅ Read  TimeZone
            TimeZone ist = TimeZone.getTimeZone("Asia/Kolkata");

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
            sdf.setTimeZone(ist);

            String timestamp = sdf.format(new Date());

            String outputDir = "test-output/" + timestamp;
            System.setProperty("testng.output.dir", outputDir);

            new File(outputDir).mkdirs();

////            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
//            System.setProperty("testng.output.dir", "test-output/" + timestamp);
//            new File("test-output/" + timestamp).mkdirs();
        }
    }

