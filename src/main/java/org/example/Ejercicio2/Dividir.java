package org.example.Ejercicio2;

public class Dividir implements Operacion{
    @Override
    public double operacion(double valor1, double valor2) {
        if (valor2 == 0){
            throw new RuntimeException("no se puede dividir por 0");
        }
        return valor1 / valor2;
    }
}
