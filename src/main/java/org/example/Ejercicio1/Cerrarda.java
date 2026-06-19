package org.example.Ejercicio1;

public class Cerrarda implements EstadoPuerta{
    private final static String ESTADO = "cerrada";
    private Puerta puerta;

    public Cerrarda(Puerta puerta) {
        this.puerta = puerta;
    }

    @Override
    public void abrirPuerta() {
        System.out.print("Abriendo la puerta...");
        puerta.nuevoEstado(new Abrierta(puerta));
    }

    @Override
    public void cerrarPuerta() {
        System.out.println("no se puede cerrar una puerta cerrada");
    }

    @Override
    public String estado() {
        return ESTADO;
    }
}
