package com.nttdata.stepsdefinitions;

import com.nttdata.screens.CarritoPage;
import com.nttdata.screens.GaleriaPage;
import com.nttdata.screens.ProductoPage;
import io.appium.java_client.InteractsWithApps;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;

public class CarritoSteps {

    private static final String APP_PACKAGE = "com.saucelabs.mydemoapp.android";

    @Steps
    GaleriaPage galeriaPage;

    @Steps
    ProductoPage productoPage;

    @Steps
    CarritoPage carritoPage;

    private int unidadesEsperadas;

    @Before
    public void reiniciarEstadoAntesDeCadaEscenario() {
        WebDriver driver = galeriaPage.getDriver();
        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }

        if (driver instanceof InteractsWithApps) {
            InteractsWithApps appDriver = (InteractsWithApps) driver;
            appDriver.terminateApp(APP_PACKAGE);
            appDriver.activateApp(APP_PACKAGE);
        }

        galeriaPage.validarPantallaCargada();
    }

    @Given("estoy en la aplicacion de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        galeriaPage.validarPantallaCargada();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        galeriaPage.validarPantallaCargada();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoUnidadesDelSiguienteProducto(int unidades, String producto) {
        this.unidadesEsperadas = unidades;
        galeriaPage.seleccionarProductoPorNombre(producto);
        productoPage.agregarUnidadesAlCarrito(unidades);
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        carritoPage.validarUnidadesEnCarrito(unidadesEsperadas);
    }
}

