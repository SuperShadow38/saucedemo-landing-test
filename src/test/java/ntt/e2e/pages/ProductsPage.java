package ntt.e2e.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

import java.util.Locale;

public class ProductsPage extends PageObject {

    @FindBy(css = "[data-test='title']")
    private WebElementFacade productsTitle;

    @FindBy(className = "shopping_cart_link")
    private WebElementFacade shoppingCartLink;

    @FindBy(className = "shopping_cart_badge")
    private WebElementFacade shoppingCartBadge;

    public void waitUntilLoaded() {
        productsTitle.waitUntilVisible();
    }

    public void addProductToCart(String productName) {
        By addToCartButton = By.id("add-to-cart-" + toSauceDemoId(productName));
        find(addToCartButton).waitUntilClickable().click();
    }

    private String toSauceDemoId(String productName) {
        return productName
                .toLowerCase(Locale.US)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
    }

    public int getCartItemCount() {
        return Integer.parseInt(shoppingCartBadge.waitUntilVisible().getText());
    }

    public void openCart() {
        shoppingCartLink.waitUntilClickable().click();
    }
}
