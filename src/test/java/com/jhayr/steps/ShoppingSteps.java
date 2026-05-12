package com.jhayr.steps;

import com.jhayr.screens.ProductDetailScreen;
import com.jhayr.screens.ProductListScreen;
import net.thucydides.core.annotations.Step;
import org.junit.Assert;

public class ShoppingSteps {

    ProductListScreen listaProductos;
    ProductDetailScreen detalleProducto;

    private int unidadesEsperadas;
    private int badgeObtenido;

    @Step("Valido que los productos cargaron correctamente en la galería")
    public void validarCargaProductos() {
        Assert.assertTrue(
                "La galería de productos no cargó correctamente",
                listaProductos.productosCargaronCorrectamente());
    }

    @Step("Agrego {1} unidad(es) del producto: {0}")
    public void agregarProductoAlCarrito(String nombreProducto, int unidades) {
        this.unidadesEsperadas = unidades;
        listaProductos.seleccionarProducto(nombreProducto);
        detalleProducto.esperarCargaDetalle();

        if (unidades > 1) {
            detalleProducto.aumentarCantidad(unidades - 1);
        }

        int cantidadEnPantalla = detalleProducto.obtenerCantidadActual();
        Assert.assertEquals(
                "La cantidad en pantalla no coincide",
                unidades, cantidadEnPantalla);

        detalleProducto.agregarAlCarrito();
        this.badgeObtenido = detalleProducto.obtenerBadgeCarrito();

        detalleProducto.volverALista();
    }

    @Step("Valido que el carrito se actualizó correctamente")
    public void validarCarritoActualizado() {
        Assert.assertEquals(
                "El badge del carrito no muestra la cantidad esperada",
                unidadesEsperadas,
                badgeObtenido);
    }
}