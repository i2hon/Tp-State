package org.example.Ejercicio3;

public abstract class EstadoGolondrina {
    Golondrina golondrina;

    public EstadoGolondrina(Golondrina golondrina){
        this.golondrina = golondrina;
    }

    public abstract void realizarDeseo();

    protected void actualizarEstadoGolondrina(){
        if (golondrina.energia() < 50) {
            golondrina.nuevoEstado(new Debil(golondrina));
        }
        else if (golondrina.energia() > 500) {
            golondrina.nuevoEstado(new Euforia(golondrina));
        }
        else {
            golondrina.nuevoEstado(new Normal(golondrina));
        }

    }
}