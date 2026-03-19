package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class ProductoPage extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/plusIV")
    private WebElement botonAumentarCantidad;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement botonAddToCart;

    public void agregarUnidadesAlCarrito(int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("La cantidad de unidades debe ser mayor a cero");
        }

        for (int i = 1; i < unidades; i++) {
            withTimeoutOf(Duration.ofSeconds(20)).waitFor(botonAumentarCantidad);
            botonAumentarCantidad.click();
        }

        withTimeoutOf(Duration.ofSeconds(20)).waitFor(botonAddToCart);
        botonAddToCart.click();
    }
}

