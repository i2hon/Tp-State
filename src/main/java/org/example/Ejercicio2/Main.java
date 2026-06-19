package org.example.Ejercicio2;

public class Main {
    //static void main() {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        System.out.println("Estado inicial: " + calculadora.estado());

        calculadora.valor(10);

        System.out.println("Estado después de ingresar operando: " + calculadora.estado());

        calculadora.mas();
        System.out.println("Estado después de mas: " + calculadora.estado());

        calculadora.mas();
        System.out.println("Estado después de un segundo mas: " + calculadora.estado());

        calculadora.borrar();

        System.out.println("Estado después de borrar: " + calculadora.estado());

        calculadora.valor(10);

        System.out.println(calculadora.mostrar());
    }
}
//main para hacer las pruebas
class Main2 {
    public static void main(String[] args) {

        // sumar
        System.out.println("sumar");
        Calculadora calcuSuma = new Calculadora();

        calcuSuma.valor(10);
        calcuSuma.mas();
        calcuSuma.valor(10);

        System.out.println("Resultado esperado: 20.0");
        System.out.println("Resultado real: " + calcuSuma.mostrar());

        // restar
        System.out.println("restar");
        Calculadora calcuResta = new Calculadora();

        calcuResta.valor(20);
        calcuResta.menos();
        calcuResta.valor(5);

        System.out.println("Resultado esperado: 15.0");
        System.out.println("Resultado real: " + calcuResta.mostrar());

        // multiplicacion
        System.out.println("multiplicar");
        Calculadora calcuMult = new Calculadora();

        calcuMult.valor(10);
        calcuMult.multiplicar();
        calcuMult.valor(4);

        System.out.println("Resultado esperado: 40.0");
        System.out.println("Resultado real: " + calcuMult.mostrar());

        // dividir
        System.out.println("dividir");
        Calculadora calcuDiv = new Calculadora();

        calcuDiv.valor(20);
        calcuDiv.dividir();
        calcuDiv.valor(5);

        System.out.println("Resultado esperado: 4.0");
        System.out.println("Resultado real: " + calcuDiv.mostrar());
    }
}

