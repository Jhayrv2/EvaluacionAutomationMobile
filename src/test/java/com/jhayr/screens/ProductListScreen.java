package com.jhayr.screens;

import net.serenitybdd.core.pages.PageObject;
import io.appium.java_client.MobileBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductListScreen extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement tituloPantalla;

    public boolean productosCargaronCorrectamente() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                org.openqa.selenium.By.id("com.saucelabs.mydemoapp.android:id/productTV")));
        return tituloPantalla.isDisplayed();
    }

    public void seleccionarProducto(String nombreProducto) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                org.openqa.selenium.By.id("com.saucelabs.mydemoapp.android:id/productTV")));
        try { Thread.sleep(1500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        WebElement producto = wait.until(ExpectedConditions.elementToBeClickable(
                MobileBy.AccessibilityId(nombreProducto)));
        producto.click();
    }

    public void validarIconoCarritoVisible() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                MobileBy.AccessibilityId("Displays number of items in your cart")));
    }

    public int obtenerCantidadCarrito() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        try {
            WebElement badge = wait.until(ExpectedConditions.presenceOfElementLocated(
                    org.openqa.selenium.By.id(
                            "com.saucelabs.mydemoapp.android:id/cartTV")));
            String texto = badge.getText().trim();
            return texto.isEmpty() ? 0 : Integer.parseInt(texto);
        } catch (Exception e) {
            return 0;
        }
    }

    public int obtenerBadgeCarrito() {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement badge = wait.until(ExpectedConditions.presenceOfElementLocated(
                    org.openqa.selenium.By.id(
                            "com.saucelabs.mydemoapp.android:id/cartTV")));
            String texto = badge.getText().trim();
            return texto.isEmpty() ? 0 : Integer.parseInt(texto);
        } catch (Exception e) {
            return 0;
        }
    }
}