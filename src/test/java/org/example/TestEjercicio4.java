package org.example;

import org.junit.jupiter.api.Test;
import org.example.Ejercicio4.*;
import static org.junit.jupiter.api.Assertions.*;

public class TestEjercicio4 {
    @Test
    public void agregarProductosPedido(){
        OrdenDeCompra ordenDeCompra = new OrdenDeCompra();
        ordenDeCompra.agregarProducto(new Producto("papas", 2000));
        ordenDeCompra.agregarProducto(new Producto("salchica", 100));
        assertEquals("papas", ordenDeCompra.productos().get(0).descripcion());
        assertEquals(2,ordenDeCompra.productos().size());
    }
    @Test
    public void agregarProductosPedidoIniciados(){
        OrdenDeCompra ordenDeCompra = new OrdenDeCompra();
        ordenDeCompra.agregarProducto(new Producto("papas", 2000));
        ordenDeCompra.confirmarCompra();
        assertThrows(IllegalStateException.class,
                () -> ordenDeCompra.agregarProducto(new Producto("taco", 100)));
    }

    @Test
    public void confirmarComprasSinProductos(){
        OrdenDeCompra ordenDeCompra = new OrdenDeCompra();
        assertThrows(IllegalStateException.class,
                ordenDeCompra::confirmarCompra);
    }

    @Test
    public void condirmarCompraCancelada(){
        OrdenDeCompra ordenDeCompra = new OrdenDeCompra();
        ordenDeCompra.cancelar();
        assertEquals("CANCELADA",ordenDeCompra.estado());
        assertThrows(IllegalStateException.class,
                ordenDeCompra::confirmarCompra);
    }

    @Test
    public void enviarPedido(){
        OrdenDeCompra ordenDeCompra = new OrdenDeCompra();
        ordenDeCompra.agregarProducto(new Producto("papas", 2000));
        ordenDeCompra.agregarProducto(new Producto("salchica", 100));
        ordenDeCompra.confirmarCompra();
        ordenDeCompra.enviar();
        assertEquals(2100,ordenDeCompra.monto());
        assertEquals("SEG-" + System.currentTimeMillis(), ordenDeCompra.numeroSeguimiento());
    }

    @Test
    public void enviarPedidoCancelado() {
        OrdenDeCompra ordenDeCompra = new OrdenDeCompra();
        ordenDeCompra.agregarProducto(new Producto("papas", 2000));
        ordenDeCompra.cancelar();
        assertThrows(IllegalStateException.class,
                ordenDeCompra::enviar);
    }

    @Test
    public void cancelarPedidoCancelado(){
        OrdenDeCompra ordenDeCompra = new OrdenDeCompra();
        ordenDeCompra.agregarProducto(new Producto("papas", 2000));
        ordenDeCompra.cancelar();
        assertThrows(IllegalStateException.class,
                ordenDeCompra::cancelar);
    }
}
