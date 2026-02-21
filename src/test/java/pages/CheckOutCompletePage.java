package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutCompletePage {
    WebDriver driver;

    private By completeHeader = By.className("complete-header");

    public CheckOutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isOrderComplete() {
        return driver.findElement(completeHeader).isDisplayed();
    }
}
