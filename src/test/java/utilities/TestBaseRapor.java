package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale; // Locale kütüphanesini ekledik

public abstract class TestBaseRapor {

    protected static ExtentReports extentReports;
    protected static ExtentSparkReporter extentSparkReporter;
    protected static ExtentTest extentTest;

    @BeforeTest(alwaysRun = true)
    public void setUpTest() {
        // !!! KRİTİK ÇÖZÜM: Bilgisayar Türkçe olsa bile Rapor İngilizce çalışsın (exceptıon hatası için)
        Locale.setDefault(Locale.ENGLISH);

        extentReports = new ExtentReports();

        String date = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        String filePath = System.getProperty("user.dir") + "/test-output/Rapor" + date + ".html";

        extentSparkReporter = new ExtentSparkReporter(filePath);
        extentReports.attachReporter(extentSparkReporter);

        extentReports.setSystemInfo("Environment", "QA");
        extentReports.setSystemInfo("Browser", ConfigReader.getProperty("browser"));
        extentReports.setSystemInfo("Automation Engineer", "Test Uzmanı");

        extentSparkReporter.config().setDocumentTitle("TestNG Otomasyon Raporu");
        extentSparkReporter.config().setReportName("Test Sonuçları");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownMethod(ITestResult result) throws IOException {
        // Eğer config hatası yüzünden test hiç başlamadıysa extentTest null olabilir.
        // Bu yüzden null değilse işlem yap diyoruz.
        if (extentTest != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                extentTest.fail(result.getName());
                extentTest.fail(result.getThrowable());
            } else if (result.getStatus() == ITestResult.SKIP) {
                extentTest.skip("Test Case is Skipped: " + result.getName());
            }
        }
    }

    @AfterTest(alwaysRun = true)
    public void tearDownTest() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}