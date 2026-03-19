package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class GaleriaPage extends PageObject {

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/productTV']")
    private WebElement tituloProducts;

    public void validarPantallaCargada() {
        withTimeoutOf(Duration.ofSeconds(20)).waitFor(tituloProducts);
    }

    public void seleccionarProductoPorNombre(String nombreProducto) {
        validarPantallaCargada();

        String textoBusqueda = nombreProducto == null ? "" : nombreProducto.trim();
        String textoEscapado = textoBusqueda.replace("\"", "\\\"");

        String uiScroll = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                "new UiSelector().descriptionContains(\"" + textoEscapado + "\"))";
        find(AppiumBy.androidUIAutomator(uiScroll));

        String productoXpath = "//android.widget.ImageView[@content-desc='" + textoBusqueda + "']";
        WebElement producto = find(By.xpath(productoXpath));
        withTimeoutOf(Duration.ofSeconds(20)).waitFor(producto);
        producto.click();
    }
}

