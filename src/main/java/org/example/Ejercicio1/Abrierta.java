package org.example.Ejercicio1;

public class Abrierta implements EstadoPuerta{
    private final static String ESTADO = "abierta";
    private Puerta puerta;

    public Abrierta(Puerta puerta) {
        this.puerta = puerta;
    }

    @Override
    public void abrirPuerta() {
        System.out.println("NO se puede abrir una puerta abierta");
    }

    @Override
    public void cerrarPuerta() {
        System.out.println("Cerrando la puerta...");
        puerta.nuevoEstado(new Cerrarda(puerta));
    }

    @Override
    public String estado() {
        return ESTADO;
    }
}
