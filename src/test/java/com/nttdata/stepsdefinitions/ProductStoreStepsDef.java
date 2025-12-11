package com.nttdata.stepsdefinitions;

import com.nttdata.steps.*;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class ProductStoreStepsDef {

    private WebDriver driver;
    private HomeSteps homeSteps;
    private ProductDetailsPageSteps productDetailsPageSteps;
    private ProductAddedPopupSteps productAddedPopupSteps;
    private ShoppingCartSteps shoppingCartSteps;

    @Dado("estoy en la página de la tienda")
    public void estoyEnLaPáginaDeLaTienda() {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store");
        screenShot();
    }

    @Y("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        this.homeSteps = new HomeSteps(driver);
        this.homeSteps.login();

        LoginSteps loginSteps = new LoginSteps(driver);
        loginSteps.typeEmail(usuario);
        loginSteps.typePassword(clave);
        loginSteps.login();
        screenShot();
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        this.homeSteps.navigateCategory(categoria);
        CategoryResultsSteps categoryResultsSteps = new CategoryResultsSteps(driver);
        categoryResultsSteps.selectSubcategory(subcategoria);

        CategoryResultsSteps categoryResultsSteps1 = new CategoryResultsSteps(driver);
        categoryResultsSteps1.selectProduct();
        screenShot();
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        this.productDetailsPageSteps = new ProductDetailsPageSteps(driver);
        this.productDetailsPageSteps.addQuantity(cantidad);
        screenShot();
    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        this.productDetailsPageSteps.addToCart();
        this.productAddedPopupSteps = new ProductAddedPopupSteps(driver);
        Assertions.assertTrue(this.productAddedPopupSteps.getModal());
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        BigDecimal price = this.productAddedPopupSteps.getPrice();
        int quantity = this.productAddedPopupSteps.getQuantity();
        BigDecimal totalPrice = this.productAddedPopupSteps.getTotalPrice();

        BigDecimal expectedTotal = price.multiply(new BigDecimal(quantity)).setScale(2, RoundingMode.HALF_UP);

        Assertions.assertEquals(expectedTotal, totalPrice);
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        this.productAddedPopupSteps.buyProduct();
        screenShot();
    }

    @Entonces("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        this.shoppingCartSteps = new ShoppingCartSteps(driver);
        String title = this.shoppingCartSteps.getTitle();
        Assertions.assertEquals("CARRITO", title);
    }

    @Y("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        int quantity = this.shoppingCartSteps.getQuantity();
        BigDecimal price = this.shoppingCartSteps.getPrice();
        BigDecimal totalPrice = this.shoppingCartSteps.getTotalPrice();

        BigDecimal expectedTotal = price.multiply(new BigDecimal(quantity)).setScale(2, RoundingMode.HALF_UP);
        Assertions.assertEquals(expectedTotal, totalPrice);
    }
}
