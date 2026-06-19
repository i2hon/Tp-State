package org.example.Ejercicio1;

public class Main  {
    //static void main() {
    public static void main(String[] args) {
        Puerta puerta = new Puerta();

        System.out.println("Estado inicial: " + puerta.estado());

        puerta.abrir();

        System.out.println("Estado después de abrir: " + puerta.estado());

        puerta.abrir();

        System.out.println("Estado después de intentar abrir de nuevo: " + puerta.estado());

        puerta.cerrar();

        System.out.println("Estado después de cerrar: " + puerta.estado());

        puerta.cerrar();

        System.out.println("Estado después de intentar cerrar de nuevo: " + puerta.estado());
    }
}
