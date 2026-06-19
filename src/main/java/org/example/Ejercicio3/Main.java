package org.example.Ejercicio3;

public class Main {
    public static void main(String[] args) {
        //se crea la golondina
        Golondrina golondrina = new Golondrina();

        //se raliza el dese en estado Debil
        golondrina.realizarDeseo();

        //se realiza el dese en estado euforia
        //para que tenga mas de 500 de energia come otros 42 gramos, 295+(42*5)=505= estado efuoria
        golondrina.comer(42);
        golondrina.realizarDeseo();

        //se rañoza eñ deseo en estado normal
        golondrina.realizarDeseo();
    }
}
