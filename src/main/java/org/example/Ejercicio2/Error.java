package org.example.Ejercicio2;

public class Error implements EstadoCalculadora{
    static final double VALOR_INICIAL = 0.0;
    static final String MSG_ESTADO_ERROR = "La calculadora está en estado de error";
    private final static String NOMBRE = "error";
    private Calculadora calculadora;

    public Error(Calculadora calculadora) {
        this.calculadora = calculadora;
    }

    @Override
    public void borrar() {
        this.calculadora.cambiarValorAcumulado(VALOR_INICIAL);
        this.calculadora.nuevoEstado(new Inicial(calculadora));
    }

    @Override
    public void sumar() {
        throw new RuntimeException(MSG_ESTADO_ERROR);
    }

    @Override
    public String mostrarResultado() {
        return MSG_ESTADO_ERROR;
    }

    @Override
    public void valor(double valor) {
        throw new RuntimeException(MSG_ESTADO_ERROR);
    }

    @Override
    public String name() {
        return NOMBRE;
    }

    @Override
    public void menos() {
        throw new RuntimeException(MSG_ESTADO_ERROR);
    }

    @Override
    public void dividido() {
        throw new RuntimeException(MSG_ESTADO_ERROR);
    }

    @Override
    public void por() {
        throw new RuntimeException(MSG_ESTADO_ERROR);
    }
}
