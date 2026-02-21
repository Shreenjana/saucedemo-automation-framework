package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import pages.ProductPage;
import utils.DriverFactory;
import utils.TestDataReader;

public class LoginSteps {
    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    ProductPage productsPage = new ProductPage(DriverFactory.getDriver());

    @Given("I login as a standard user")
    public void loginAsStandardUser() {
        String username = TestDataReader.getUser("validUser", "username");
        String password = TestDataReader.getUser("validUser", "password");
        loginPage.login(username, password);
        Assert.assertTrue(productsPage.isProductsPageDisplayed());
    }

    @Given("I attempt login with invalid credentials")
    public void attemptInvalidLogin() {
        String username = TestDataReader.getUser("invalidUser", "username");
        String password = TestDataReader.getUser("invalidUser", "password");
        loginPage.login(username, password);
    }

    @Then("I should see an authentication error message")
    public void verifyErrorMessage() {
        Assert.assertTrue(loginPage.isErrorDisplayed());
    }
}