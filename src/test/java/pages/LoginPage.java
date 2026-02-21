package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtil;

public class LoginPage {
    WebDriver driver;
    WaitUtil waitUtil;

    private By username = By.id("user-name");
    private By password = By.id("password");
    private By loginBtn = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtil = new WaitUtil(driver);
    }
    public void login(String user, String pass) {
        waitUtil.waitForVisibility(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
    public boolean isErrorDisplayed() {
        return waitUtil.waitForVisibility(errorMessage).isDisplayed();
    }
}
