package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class CarritoPage extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement badgeCarrito;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    private WebElement botonMenu;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/itemTV' and @text='Catalog']")
    private WebElement opcionCatalog;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/productTV']")
    private WebElement tituloProducts;

    public String obtenerTextoBadgeCarrito() {
        withTimeoutOf(Duration.ofSeconds(20)).waitFor(badgeCarrito);
        return badgeCarrito.getText().trim();
    }

    public void validarUnidadesEnCarrito(int unidadesEsperadas) {
        String valorActual = obtenerTextoBadgeCarrito();
        Assert.assertEquals(String.valueOf(unidadesEsperadas), valorActual);
        volverACatalogo();
    }

    public void volverACatalogo() {
        withTimeoutOf(Duration.ofSeconds(20)).waitFor(botonMenu);
        botonMenu.click();

        WebElement catalog = opcionCatalog;
        try {
            withTimeoutOf(Duration.ofSeconds(10)).waitFor(opcionCatalog);
        } catch (Exception ignored) {
            catalog = find(By.id("com.saucelabs.mydemoapp.android:id/itemTV"));
            withTimeoutOf(Duration.ofSeconds(10)).waitFor(catalog);
        }

        catalog.click();
        withTimeoutOf(Duration.ofSeconds(20)).waitFor(tituloProducts);
    }
}

