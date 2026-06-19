package org.example.Ejercicio4;

import java.util.ArrayList;
import java.util.List;

public class OrdenDeCompra {
    static final String MSG_ERROR_PREPARACION = "La orden solo puede pasar a preparacion desde iniciada";
    static final String MSG_ERROR_SIN_PRODUCTOS = "La orden debe tener al menos un producto";
    static final String MSG_ERROR_ENVIAR = "La orden solo puede enviarse desde en preparacion";
    static final String MSG_ERROR_CANCELAR = "La orden no puede cancelarse en este estado";
    static final String MSG_ERROR_AGREGAR_PRODUCTO = "No se pueden agregar productos en este estado";
    private EstadoCompra estado;
    private List<Producto> productos;
    private double monto;
    private String numeroSeguimiento;

    public OrdenDeCompra() {
        this.estado = new Iniciada(this);
        this.productos = new ArrayList<>();
        this.monto = 0;
        this.numeroSeguimiento = null;
    }

    public void agregarProducto(Producto producto) {
        estado.agregarProductoOrden(producto);
    }

    public void confirmarCompra() {
        //como no importa el estado para que la lista de productos este basia no lo pongo en iniciada aunque podria
        if (this.productos.isEmpty()) {
            throw new IllegalStateException(MSG_ERROR_SIN_PRODUCTOS);
        }
        estado.confirmarOrdenCompra();
        this.monto = calcularMonto();
    }

    public void enviar() {
        estado.enviarOrden();
    }

    public void cancelar() {
        estado.cancelarOrden();
    }

    public String estado() {
        return this.estado.estado();
    }

    public double monto() {
        return this.monto;
    }

    public String numeroSeguimiento() {
        return this.numeroSeguimiento;
    }

    public List<Producto> productos() {
        return new ArrayList<>(this.productos);
    }

    private double calcularMonto() {
        return this.productos.stream().mapToDouble(Producto::precio).sum();
    }

    private String generarNumeroSeguimiento() {
        return "SEG-" + System.currentTimeMillis();
    }

    public void agregar(Producto producto) {
        this.productos.add(producto);
    }

    public void nuevoEstado(EstadoCompra estado2){
        this.estado = estado2;
    }

    public void asignarNumeroSeguimiento() {
        this.numeroSeguimiento = generarNumeroSeguimiento();
    }

}