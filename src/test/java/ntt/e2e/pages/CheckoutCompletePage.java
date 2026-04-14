package ntt.e2e.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class CheckoutCompletePage extends PageObject {

    @FindBy(id = "checkout_complete_container")
    private WebElementFacade checkoutCompleteContainer;

    @FindBy(className = "complete-header")
    private WebElementFacade completeHeader;

    public void waitUntilLoaded() {
        checkoutCompleteContainer.waitUntilVisible();
    }

    public String getConfirmationMessage() {
        waitUntilLoaded();
        return completeHeader.getText().trim();
    }
}
