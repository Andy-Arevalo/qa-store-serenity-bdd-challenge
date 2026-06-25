package com.curso.store.steps;

import com.curso.store.pages.CartPage;
import com.curso.store.pages.CatalogPage;
import com.curso.store.pages.CheckoutPage;
import com.curso.store.pages.ConfirmationPage;
import com.curso.store.pages.LoginPage;
import com.curso.store.pages.ProductDetailPage;
import com.curso.store.pages.WishlistPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class CompraCatalogoFiltradoFavoritosStepDefinitions {

    @Steps
    LoginPage loginPage;

    @Steps
    CatalogPage catalogPage;

    @Steps
    WishlistPage wishlistPage;

    @Steps
    ProductDetailPage productDetailPage;

    @Steps
    CartPage cartPage;

    @Steps
    CheckoutPage checkoutPage;

    @Steps
    ConfirmationPage confirmationPage;

    @When("filtra la categoria {string}")
    public void filtraLaCategoria(String category) {
        catalogPage.filterByCategory(category);
    }

    @When("define el rango de precio entre {string} y {string}")
    public void defineElRangoDePrecioEntre(String min, String max) {
        catalogPage.filterByPriceRange(min, max);
        catalogPage.applyFilters();
    }

    @When("ordena los resultados por precio de mayor a menor")
    public void ordenaLosResultadosPorPrecioDeMayorAMenor() {
        catalogPage.sortByPriceDescending();
    }

    @Then("debe ver {int} productos disponibles")
    public void debeVerProductosDisponibles(int expectedCount) {
        assertThat(catalogPage.visibleProductCount())
                .as("La grilla filtrada debe mostrar la cantidad esperada de productos")
                .isEqualTo(expectedCount);
    }

    @Then("el primer resultado debe ser {string}")
    public void elPrimerResultadoDebeSer(String productName) {
        assertThat(catalogPage.firstProductName())
                .as("El primer producto ordenado por precio descendente debe ser el esperado")
                .isEqualTo(productName);
    }

    @When("agrega {string} a favoritos")
    public void agregaAFavoritos(String productName) {
        catalogPage.addToWishlist(productName);
    }

    @When("abre su lista de favoritos")
    public void abreSuListaDeFavoritos() {
        catalogPage.openWishlist();
    }

    @Then("debe ver {string} en favoritos")
    public void debeVerEnFavoritos(String productName) {
        assertThat(wishlistPage.isDisplayed())
                .as("La pagina de favoritos debe estar visible")
                .isTrue();

        assertThat(wishlistPage.hasProduct(productName))
                .as("El producto agregado debe estar en favoritos")
                .isTrue();
    }

    @When("abre el detalle de {string}")
    public void abreElDetalleDe(String productName) {
        wishlistPage.openProductDetail(productName);

        assertThat(productDetailPage.isDisplayed())
                .as("El detalle del producto debe estar visible")
                .isTrue();

        assertThat(productDetailPage.productName())
                .as("El detalle debe corresponder al producto solicitado")
                .isEqualTo(productName);
    }

    @When("selecciona {int} unidades del producto")
    public void seleccionaUnidadesDelProducto(int quantity) {
        for (int i = 1; i < quantity; i++) {
            productDetailPage.increaseQuantity();
        }

        assertThat(productDetailPage.selectedQuantity())
                .as("La cantidad seleccionada debe coincidir con lo solicitado")
                .isEqualTo(String.valueOf(quantity));
    }

    @When("agrega el producto al carrito")
    public void agregaElProductoAlCarrito() {
        productDetailPage.addToCart();
        catalogPage.openCart();
    }

    @Then("debe ver {string} con cantidad {int} en el carrito")
    public void debeVerConCantidadEnElCarrito(String productName, int expectedQuantity) {
        assertThat(cartPage.isDisplayed())
                .as("El carrito debe estar visible")
                .isTrue();

        assertThat(cartPage.hasProduct(productName))
                .as("El carrito debe contener el producto agregado")
                .isTrue();

        assertThat(cartPage.quantityOf(productName))
                .as("La cantidad en el carrito debe coincidir con la seleccionada en el detalle")
                .isEqualTo(String.valueOf(expectedQuantity));
    }

    @Then("el subtotal del carrito debe ser {string}")
    public void elSubtotalDelCarritoDebeSer(String expectedSubtotal) {
        assertThat(cartPage.subtotal())
                .as("El subtotal del carrito debe reflejar precio por cantidad")
                .contains(expectedSubtotal);
    }

    @When("completa el checkout seleccionando {string}")
    public void completaElCheckoutSeleccionando(String shippingMethod) {
        cartPage.proceedToCheckout();

        assertThat(checkoutPage.isDisplayed())
                .as("El checkout debe estar visible")
                .isTrue();

        checkoutPage.fillCustomerInformation();
        checkoutPage.continueToShipping();
        checkoutPage.selectPickupShipping();
        checkoutPage.continueToReview();

        assertThat(checkoutPage.reviewIsDisplayed())
                .as("La revision del pedido debe estar visible antes de confirmar")
                .isTrue();

        assertThat(checkoutPage.reviewedShippingMethod())
                .as("La revision debe reflejar el metodo de envio seleccionado")
                .contains(shippingMethod);

        assertThat(checkoutPage.reviewedShippingPrice())
                .as("El metodo de envio seleccionado debe ser gratuito")
                .contains("Gratis");

        checkoutPage.confirmOrder();
    }

    @Then("la confirmacion debe incluir {string}")
    public void laConfirmacionDebeIncluir(String productName) {
        assertThat(confirmationPage.confirmedProductName())
                .as("La confirmacion debe listar el producto comprado")
                .contains(productName);
    }

    @Then("el envio confirmado debe ser {string}")
    public void elEnvioConfirmadoDebeSer(String expectedShipping) {
        assertThat(confirmationPage.confirmedShipping())
                .as("La confirmacion debe reflejar el envio gratuito seleccionado")
                .contains(expectedShipping);
    }

    @Given("el usuario bloqueado intenta ingresar a QA Store")
    public void elUsuarioBloqueadoIntentaIngresarAQaStore() {
        loginPage.openLoginPage();
        loginPage.clearStoreData();

        assertThat(loginPage.isDisplayed())
                .as("La pagina de login debe estar visible antes de autenticar")
                .isTrue();
    }

    @When("inicia sesion con credenciales validas pero cuenta bloqueada")
    public void iniciaSesionConCredencialesValidasPeroCuentaBloqueada() {
        loginPage.loginAs("bloqueado", "bloqueado123");
    }

    @Then("no debe acceder al catalogo y la tienda marca el intento fallido")
    public void noDebeAccederAlCatalogoYLaTiendaMarcaElIntentoFallido() {
        assertThat(loginPage.isDisplayed())
                .as("El usuario bloqueado debe permanecer en el inicio de sesion sin acceder al catalogo")
                .isTrue();

        assertThat(loginPage.errorIsVisible())
                .as("La tienda debe marcar el intento fallido mostrando el aviso de error de login")
                .isTrue();
    }
}
