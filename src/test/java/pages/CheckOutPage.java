package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtil;

public class CheckOutPage {
    WebDriver driver;
    WaitUtil waitUtil;

    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By finishBtn = By.id("finish");
    private By overviewTitle = By.className("title");

    public CheckOutPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtil = new WaitUtil(driver);
    }

    public void enterDetails(String fName, String lName, String zip) {
        waitUtil.waitForVisibility(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(postalCode).sendKeys(zip);
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
        waitUtil.waitForVisibility(overviewTitle);
    }

    public void clickFinish() {
        waitUtil.waitForClickable(finishBtn).click();
    }
}
