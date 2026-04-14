package ntt.e2e.steps;

import net.serenitybdd.annotations.Step;
import ntt.e2e.model.CheckoutCustomer;
import ntt.e2e.pages.CartPage;
import ntt.e2e.pages.CheckoutCompletePage;
import ntt.e2e.pages.CheckoutInformationPage;
import ntt.e2e.pages.CheckoutOverviewPage;
import ntt.e2e.pages.LoginPage;
import ntt.e2e.pages.ProductsPage;

import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SauceDemoPurchaseSteps {

    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;
    CheckoutInformationPage checkoutInformationPage;
    CheckoutOverviewPage checkoutOverviewPage;
    CheckoutCompletePage checkoutCompletePage;

    @Step("Open the SauceDemo login page")
    public void opensTheLoginPage() {
        loginPage.open();
    }

    @Step("Login with user {0}")
    public void logsInWithCredentials(String username, String password) {
        loginPage.loginAs(username, password);
    }

    @Step("The product catalog should be visible")
    public void shouldSeeTheProductCatalog() {
        productsPage.waitUntilLoaded();
    }

    @Step("Add the products {0} to the cart")
    public void addsProductsToTheCart(List<String> products) {
        for (String product : products) {
            productsPage.addProductToCart(product);
        }
        assertEquals(products.size(), productsPage.getCartItemCount(),
                "The cart badge should reflect the two selected products.");
    }

    @Step("Open the shopping cart")
    public void opensTheCart() {
        productsPage.openCart();
    }

    @Step("The cart should contain the products {0}")
    public void shouldSeeProductsInCart(List<String> expectedProducts) {
        List<String> actualProducts = cartPage.getProductNames();
        assertEquals(expectedProducts.size(), actualProducts.size(),
                "The cart should contain exactly the selected products.");
        assertTrue(actualProducts.containsAll(expectedProducts),
                "The cart should contain the expected products.");
    }

    @Step("Start the checkout flow")
    public void startsCheckout() {
        cartPage.proceedToCheckout();
    }

    @Step("Complete the checkout form with customer {0}")
    public void completesCheckoutInformation(CheckoutCustomer customer) {
        checkoutInformationPage.completeFormWith(customer);
    }

    @Step("The checkout overview should show the products {0}")
    public void shouldSeeCheckoutOverviewFor(List<String> expectedProducts) {
        List<String> overviewProducts = checkoutOverviewPage.getProductNames();
        assertEquals(expectedProducts.size(), overviewProducts.size(),
                "The checkout overview should contain exactly the selected products.");
        assertTrue(overviewProducts.containsAll(expectedProducts),
                "The checkout overview should list the expected products.");
    }

    @Step("Finish the purchase")
    public void finishesThePurchase() {
        checkoutOverviewPage.finishCheckout();
    }

    @Step("The purchase should finish with confirmation message {0}")
    public void shouldSeeOrderConfirmation(String expectedConfirmation) {
        assertEquals(normalizeConfirmation(expectedConfirmation),
                normalizeConfirmation(checkoutCompletePage.getConfirmationMessage()),
                "The final confirmation message should match the expected value.");
    }

    private String normalizeConfirmation(String confirmation) {
        return confirmation
                .toUpperCase(Locale.US)
                .replaceAll("[^A-Z ]", "")
                .replaceAll("\\s+", " ")
                .trim();
    }
}
