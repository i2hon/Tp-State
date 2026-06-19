package org.example.Ejercicio4;

public class Cancelado implements EstadoCompra{
    private final static String ESTADO = "CANCELADA";
    private OrdenDeCompra orden;

    public Cancelado(OrdenDeCompra orden) {
        this.orden = orden;
    }

    @Override
    public void agregarProductoOrden(Producto producto) {
        throw new IllegalStateException(OrdenDeCompra.MSG_ERROR_AGREGAR_PRODUCTO);
    }

    @Override
    public void confirmarOrdenCompra() {
        throw new IllegalStateException(OrdenDeCompra.MSG_ERROR_PREPARACION);
    }

    @Override
    public void enviarOrden() {
        throw new IllegalStateException(OrdenDeCompra.MSG_ERROR_ENVIAR);
    }

    @Override
    public void cancelarOrden() {
        throw new IllegalStateException(OrdenDeCompra.MSG_ERROR_CANCELAR);
    }

    @Override
    public String estado() {
        return ESTADO;
    }
}
