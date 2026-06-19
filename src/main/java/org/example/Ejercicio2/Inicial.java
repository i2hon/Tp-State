package org.example.Ejercicio2;

public class Inicial implements EstadoCalculadora{
    private final static String NOMBRE = "inicial";
    static final double VALOR_INICIAL = 0.0;
    private Calculadora calculadora;

    public Inicial(Calculadora calculadora) {
        this.calculadora = calculadora;
    }

    @Override
    public void borrar() {
        this.calculadora.cambiarValorAcumulado(VALOR_INICIAL);
        this.calculadora.nuevoEstado(new Inicial(calculadora));
    }

    @Override
    public void sumar() {
        calculadora.nuevoEstado(new EsperandoOperaciones(calculadora, new Sumar()));
    }

    @Override
    public String mostrarResultado() {
        return String.valueOf(calculadora.valorAcumulado());
    }

    @Override
    public void valor(double valor) {
        calculadora.cambiarValorAcumulado(valor);
    }

    @Override
    public String name() {
        return NOMBRE;
    }

    @Override
    public void menos() {
        calculadora.nuevoEstado(new EsperandoOperaciones(calculadora, new Restar()));
    }

    @Override
    public void dividido() {
        calculadora.nuevoEstado(new EsperandoOperaciones(calculadora, new Dividir()));
    }

    @Override
    public void por() {
        calculadora.nuevoEstado(new EsperandoOperaciones(calculadora, new Multiplicacion()));
    }
}
