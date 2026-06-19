package org.example.Ejercicio2;

public class Calculadora {
    private double valorAcumulado;
    private EstadoCalculadora estado;

    public Calculadora() {
        this.estado = new Inicial(this);
    }

    String estado() {
        return this.estado.name();
    }

    public void mas() {
        estado.sumar();
    }

    public void menos() {
        estado.menos();
    }

    public void dividir() {
        estado.dividido();
    }

    public void multiplicar() {
        estado.por();
    }

    public void borrar() {
        this.estado.borrar();
    }

    public void valor(double valor) {
        estado.valor(valor);
    }

    public String mostrar() {
        return estado.mostrarResultado();
    }

    public void nuevoEstado(EstadoCalculadora estado){
        this.estado = estado;
    }

    public void cambiarValorAcumulado(double valor) {
        this.valorAcumulado = valor;
    }

    public double valorAcumulado(){
        return valorAcumulado;
    }
}