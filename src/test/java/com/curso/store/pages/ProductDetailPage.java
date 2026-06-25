package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ProductDetailPage extends PageObject {

    private static final By DETAIL_NAME = By.cssSelector("[data-test='detail-name']");
    private static final By QTY_PLUS = By.cssSelector("[data-test='btn-qty-plus']");
    private static final By QTY_MINUS = By.cssSelector("[data-test='btn-qty-minus']");
    private static final By QTY_INPUT = By.cssSelector("[data-test='input-quantity']");
    private static final By ADD_TO_CART = By.cssSelector("[data-test='product-detail'] [data-test='btn-add-to-cart']");

    @Step("Verificar que el detalle del producto esta visible")
    public boolean isDisplayed() {
        return $(DETAIL_NAME).isVisible();
    }

    @Step("Leer el nombre del producto en detalle")
    public String productName() {
        return $(DETAIL_NAME).getText();
    }

    @Step("Aumentar la cantidad seleccionada")
    public void increaseQuantity() {
        $(QTY_PLUS).click();
    }

    @Step("Disminuir la cantidad seleccionada")
    public void decreaseQuantity() {
        $(QTY_MINUS).click();
    }

    @Step("Leer la cantidad seleccionada")
    public String selectedQuantity() {
        return $(QTY_INPUT).getValue();
    }

    @Step("Agregar el producto al carrito desde el detalle")
    public void addToCart() {
        $(ADD_TO_CART).click();
    }
}
