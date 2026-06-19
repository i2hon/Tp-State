package org.example.Ejercicio3;

public class Normal extends EstadoGolondrina {

    public Normal(Golondrina golondrina) {
        super(golondrina);
    }

    @Override
    public void realizarDeseo() {
        //prueba aver si ocurre
        System.out.println("Se realizo el deseo del estado normal");
    }
}