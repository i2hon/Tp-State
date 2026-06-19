package org.example.Ejercicio2;

public class EsperandoOperaciones implements EstadoCalculadora{
    static final double VALOR_INICIAL = 0.0;
    private final static String NOMBRE = "esperando operacion";
    private Operacion operacion;

    private Calculadora calculadora;

    public EsperandoOperaciones(Calculadora calculadora, Operacion operacion) {
        this.calculadora = calculadora;
        this.operacion = operacion;
    }

    @Override
    public void borrar() {
        this.calculadora.nuevoEstado(new Inicial(calculadora));
        this.calculadora.cambiarValorAcumulado(VALOR_INICIAL);
    }

    @Override
    public void sumar() {
        calculadora.nuevoEstado(new Error(calculadora));
    }

    @Override
    public String mostrarResultado() {
        calculadora.nuevoEstado(new Error(calculadora));
        return Error.MSG_ESTADO_ERROR;
    }

    @Override
    public void valor(double valor) {
        try {
            this.calculadora.nuevoEstado(new Inicial(calculadora));
            calculadora.cambiarValorAcumulado(operacion.operacion(calculadora.valorAcumulado(), valor));
        }catch (RuntimeException e){
            this.calculadora.nuevoEstado(new Error(calculadora));
        }

    }

    @Override
    public String name() {
        return NOMBRE;
    }

    @Override
    public void menos() {
        calculadora.nuevoEstado(new Error(calculadora));
    }

    @Override
    public void dividido() {
        calculadora.nuevoEstado(new Error(calculadora));
    }

    @Override
    public void por() {
        calculadora.nuevoEstado(new Error(calculadora));
    }
}
