package org.example.Ejercicio4;

public class Iniciada implements EstadoCompra{
    private final static String ESTADO = "INICIADA";
    OrdenDeCompra orden;

    public Iniciada(OrdenDeCompra orden){
        this.orden = orden;
    }

    @Override
    public void agregarProductoOrden(Producto producto) {
        orden.agregar(producto);
    }

    @Override
    public void confirmarOrdenCompra() {
        /* aci quedaria con la condicon de que la lista de productos no este vacia dentro de Iniciada
        abria que borrar tambien la condicional dentro del metodo confirmarCompra
        if (orden.productos().isEmpty()) {
            throw new IllegalStateException(OrdenDeCompra.MSG_ERROR_SIN_PRODUCTOS);
        }
        */
        orden.nuevoEstado(new EnPreparacion(orden));
    }

    @Override
    public void enviarOrden() {
        throw new IllegalStateException(OrdenDeCompra.MSG_ERROR_ENVIAR);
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
