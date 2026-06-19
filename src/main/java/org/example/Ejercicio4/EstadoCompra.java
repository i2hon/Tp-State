package org.example.Ejercicio4;

public interface EstadoCompra {
    void agregarProductoOrden(Producto producto);

    void confirmarOrdenCompra();

    void enviarOrden();

    void cancelarOrden();

    String estado();
}
