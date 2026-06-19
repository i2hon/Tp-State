package org.example.Ejercicio1;

public class Puerta {
    private EstadoPuerta estadoPuerta;

    public Puerta() {
        this.estadoPuerta = new Cerrarda(this);
    }


    public String estado() {
        return estadoPuerta.estado();
    }

    public void abrir() {
        this.estadoPuerta.abrirPuerta();
    }

    public void cerrar() {
        this.estadoPuerta.cerrarPuerta();
    }

    public void nuevoEstado(EstadoPuerta estadoPuerta) {
        this.estadoPuerta = estadoPuerta;
    }
}
