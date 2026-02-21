package steps;

import com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.*;
import utils.DriverFactory;
import utils.TestDataReader;

public class PurchaseSteps {

    ProductPage productsPage = new ProductPage(DriverFactory.getDriver());
    CartPage cartPage = new CartPage(DriverFactory.getDriver());
    CheckOutPage checkoutPage = new CheckOutPage(DriverFactory.getDriver());
    CheckOutCompletePage completePage = new CheckOutCompletePage(DriverFactory.getDriver());

    @When("I add {string} to the cart")
    public void addProductToCart(String product) {
        productsPage.addProductToCart(product);
        Assert.assertEquals(productsPage.getCartBadgeCount(), "1");
        productsPage.clickCart();
    }

    @And("I checkout with valid customer details")
    public void checkoutWithDetails() {
        cartPage.clickCheckout();
        JsonNode checkout = TestDataReader.getCheckoutData();
        checkoutPage.enterDetails(checkout.get("firstName").asText(), checkout.get("lastName").asText(), checkout.get("postalCode").asText());
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();
    }

    @Then("I should see the order confirmation page")
    public void verifyOrderComplete() {
        Assert.assertTrue(completePage.isOrderComplete());
    }
}