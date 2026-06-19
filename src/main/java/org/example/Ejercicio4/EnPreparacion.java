package org.example.Ejercicio4;

public class EnPreparacion implements EstadoCompra{
    private final static String ESTADO = "EN_PREPARACION";
    private OrdenDeCompra orden;

    public EnPreparacion(OrdenDeCompra orden) {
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
        orden.nuevoEstado(new Envio(orden));
        orden.asignarNumeroSeguimiento();
    }

    @Override
    public void cancelarOrden() {
        orden.nuevoEstado(new Cancelado(orden));
    }

    @Override
    public String estado() {
        return ESTADO;
    }
}
