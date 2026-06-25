package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class WishlistPage extends PageObject {

    private static final By WISHLIST_TITLE = By.cssSelector("[data-test='wishlist-title']");
    private static final By WISHLIST_GRID = By.cssSelector("[data-test='wishlist-grid']");

    private By productCardByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()='" + productName + "']]"
        );
    }

    private By productNameLinkByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()='" + productName + "']]" +
                "//*[@data-test='product-name']"
        );
    }

    @Step("Verificar que la pagina de favoritos esta visible")
    public boolean isDisplayed() {
        return $(WISHLIST_TITLE).isVisible();
    }

    @Step("Verificar que el producto esta en favoritos")
    public boolean hasProduct(String productName) {
        return $(WISHLIST_GRID).isVisible() && $(productCardByName(productName)).isVisible();
    }

    @Step("Abrir el detalle del producto desde favoritos")
    public void openProductDetail(String productName) {
        $(productNameLinkByName(productName)).click();
    }
}
