package ntt.e2e.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CheckoutOverviewPage extends PageObject {

    @FindBy(id = "checkout_summary_container")
    private WebElementFacade checkoutSummaryContainer;

    @FindBy(id = "finish")
    private WebElementFacade finishButton;

    public void waitUntilLoaded() {
        checkoutSummaryContainer.waitUntilVisible();
    }

    public List<String> getProductNames() {
        waitUntilLoaded();
        return findAll(By.cssSelector(".inventory_item_name"))
                .stream()
                .map(WebElementFacade::getText)
                .toList();
    }

    public void finishCheckout() {
        finishButton.waitUntilClickable().click();
    }
}
