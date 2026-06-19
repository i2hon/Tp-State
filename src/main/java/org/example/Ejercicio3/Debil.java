package org.example.Ejercicio3;

public class Debil extends EstadoGolondrina {

    public Debil(Golondrina golondrina) {
        super(golondrina);
    }

    @Override
    public void realizarDeseo() {
        golondrina.comer(50);
        /*para probar ocurre todos los estado
        System.out.println("Se realizo el deceo del estado debil");
        */
    }
}