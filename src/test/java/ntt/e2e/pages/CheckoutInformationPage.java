package ntt.e2e.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import ntt.e2e.model.CheckoutCustomer;
import org.openqa.selenium.support.FindBy;

public class CheckoutInformationPage extends PageObject {

    @FindBy(className = "checkout_info")
    private WebElementFacade checkoutInfoContainer;

    @FindBy(id = "first-name")
    private WebElementFacade firstNameInput;

    @FindBy(id = "last-name")
    private WebElementFacade lastNameInput;

    @FindBy(id = "postal-code")
    private WebElementFacade postalCodeInput;

    @FindBy(id = "continue")
    private WebElementFacade continueButton;

    public void waitUntilLoaded() {
        checkoutInfoContainer.waitUntilVisible();
    }

    public void completeFormWith(CheckoutCustomer customer) {
        waitUntilLoaded();
        firstNameInput.type(customer.firstName());
        lastNameInput.type(customer.lastName());
        postalCodeInput.type(customer.postalCode());
        continueButton.waitUntilClickable().click();
    }
}
