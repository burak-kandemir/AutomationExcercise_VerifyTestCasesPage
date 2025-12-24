package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TestCasePage; // Burası kırmızı yanarsa Page sınıfının adını kontrol et
import utilities.ConfigReader;
import utilities.Driver;
import utilities.TestBaseRapor;

public class VerifyTestCase extends TestBaseRapor {

    @Test
    public void verifyTestCasesPageTest() {
        // 1. Adım: Raporu başlat
        extentTest = extentReports.createTest("Test Cases Page Navigation",
                "Kullanıcının Test Cases sayfasına başarıyla yönlendirildiği doğrulanmalı.");

        // 2. Adım: Page Sınıfını Çağır
        TestCasePage testCasesPage = new TestCasePage();

        // 3. Adım: Ana sayfaya git
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        extentTest.info("Ana sayfaya gidildi: " + ConfigReader.getProperty("url"));

        // 4. Adım: Ana sayfa doğrulaması
        String homePageTitle = Driver.getDriver().getTitle();
        Assert.assertTrue(homePageTitle.contains("Automation"), "Ana sayfa başlığı hatalı!");
        extentTest.pass("Ana sayfanın başarıyla yüklendiği doğrulandı.");

        // 5. Adım: Butona tıkla
        testCasesPage.testCasesButton.click();
        extentTest.info("'Test Cases' butonuna tıklandı.");

        // 6. Adım: Test Cases sayfasında mıyız?
        String expectedUrlPart = "test_cases";
        Assert.assertTrue(Driver.getDriver().getCurrentUrl().contains(expectedUrlPart),
                "Test Cases sayfasına gidilemedi!");

        // Başlığın görünürlüğünü doğrula
        Assert.assertTrue(testCasesPage.testCasesHeader.isDisplayed(),
                "'TEST CASES' başlığı görüntülenemedi!");

        extentTest.pass("Test Cases sayfasına başarıyla geçildiği doğrulandı.");

        // 7. Adım: Kapat
        // Driver.closeDriver(); // TestBaseRapor içinde otomatik kapatma yoksa burayı açabilirsin.
    }
}