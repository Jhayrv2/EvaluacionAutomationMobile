package com.jhayr.screens;

import net.serenitybdd.core.pages.PageObject;
import io.appium.java_client.MobileBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductDetailScreen extends PageObject {

    public void esperarCargaDetalle() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(
                org.openqa.selenium.By.id(
                        "com.saucelabs.mydemoapp.android:id/cartBt")));
    }

    public void aumentarCantidad(int vecesAdicionales) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        for (int i = 0; i < vecesAdicionales; i++) {
            WebElement botonMas = wait.until(ExpectedConditions.elementToBeClickable(
                    MobileBy.AccessibilityId("Increase item quantity")));
            botonMas.click();
        }
    }

    public int obtenerCantidadActual() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                org.openqa.selenium.By.id(
                        "com.saucelabs.mydemoapp.android:id/noTV")));
        return Integer.parseInt(campo.getText().trim());
    }

    public void agregarAlCarrito() {
        WebElement boton = getDriver().findElement(
                MobileBy.AndroidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().resourceId(" +
                                "\"com.saucelabs.mydemoapp.android:id/cartBt\"))"));
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        boton = wait.until(ExpectedConditions.elementToBeClickable(
                org.openqa.selenium.By.id(
                        "com.saucelabs.mydemoapp.android:id/cartBt")));
        boton.click();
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

    public void volverALista() {
        getDriver().navigate().back();
        try { Thread.sleep(3000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                org.openqa.selenium.By.id(
                        "com.saucelabs.mydemoapp.android:id/productTV")));
    }
}