package org.example.Ejercicio3;

public class Golondrina {
    private int energia;
    private EstadoGolondrina estado;

    public Golondrina() {
        this.energia = 45;
        this.estado = new Debil(this);
    }

    public void comer(int gramos) {
        energia += gramos * 5;
        estado.actualizarEstadoGolondrina();
    }

    public void volar(int kilometros) {
        energia -= (10 + kilometros);
        estado.actualizarEstadoGolondrina();
    }

    public void realizarDeseo() {
        estado.realizarDeseo();
    }

    public void nuevoEstado(EstadoGolondrina estado) {
        this.estado = estado;
    }

    public int energia() {
        return energia;
    }
}
