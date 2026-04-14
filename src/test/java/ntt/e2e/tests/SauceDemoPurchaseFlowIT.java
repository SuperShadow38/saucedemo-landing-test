package ntt.e2e.tests;

import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import ntt.e2e.model.CheckoutCustomer;
import ntt.e2e.steps.SauceDemoPurchaseSteps;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;

import java.util.List;

@Tag("e2e")
@ExtendWith(SerenityJUnit5Extension.class)
class SauceDemoPurchaseFlowIT {

    private static final List<String> SELECTED_PRODUCTS = List.of(
            "Sauce Labs Backpack",
            "Sauce Labs Bike Light"
    );

    private static final CheckoutCustomer CHECKOUT_CUSTOMER =
            new CheckoutCustomer("Fabio", "NTT", "090150");

    @Managed(driver = "provided")
    WebDriver driver;

    @Steps
    SauceDemoPurchaseSteps shopper;

    @Test
    @DisplayName("Should complete the SauceDemo purchase flow successfully")
    void shouldCompleteTheSauceDemoPurchaseFlowSuccessfully() {
        shopper.opensTheLoginPage();
        shopper.logsInWithCredentials("standard_user", "secret_sauce");
        shopper.shouldSeeTheProductCatalog();
        shopper.addsProductsToTheCart(SELECTED_PRODUCTS);
        shopper.opensTheCart();
        shopper.shouldSeeProductsInCart(SELECTED_PRODUCTS);
        shopper.startsCheckout();
        shopper.completesCheckoutInformation(CHECKOUT_CUSTOMER);
        shopper.shouldSeeCheckoutOverviewFor(SELECTED_PRODUCTS);
        shopper.finishesThePurchase();
        shopper.shouldSeeOrderConfirmation("THANK YOU FOR YOUR ORDER");
    }
}
