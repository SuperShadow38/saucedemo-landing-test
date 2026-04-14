package ntt.e2e.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends PageObject {

    @FindBy(id = "cart_contents_container")
    private WebElementFacade cartContentsContainer;

    @FindBy(id = "checkout")
    private WebElementFacade checkoutButton;

    public void waitUntilLoaded() {
        cartContentsContainer.waitUntilVisible();
    }

    public List<String> getProductNames() {
        waitUntilLoaded();
        return findAll(By.cssSelector(".inventory_item_name"))
                .stream()
                .map(WebElementFacade::getText)
                .toList();
    }

    public void proceedToCheckout() {
        checkoutButton.waitUntilClickable().click();
    }
}
