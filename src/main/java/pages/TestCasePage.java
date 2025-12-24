package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class TestCasePage {

    // Constructor: Bu sayfayı "canlandıran" kod bloğu
    public TestCasePage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    // 1. Element: Ana sayfadaki Test Cases butonu
    @FindBy(xpath = "//a[contains(text(),'Test Cases')]")
    public WebElement testCasesButton;

    // 2. Element: Test Cases sayfasındaki başlık
    @FindBy(xpath = "//h2[@class='title text-center']//b")
    public WebElement testCasesHeader;
}