package org.example.Ejercicio3;

public class Euforia extends EstadoGolondrina {

    public Euforia(Golondrina golondrina) {
        super(golondrina);
    }

    @Override
    public void realizarDeseo() {
        golondrina.volar(10);
        /*prueba aver si ocurre
        System.out.println("Se realizo el deceo del estado euforia");
        */
    }

}