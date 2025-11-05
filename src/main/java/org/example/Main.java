package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // este procedimiento es una calculadora que hace noseque......
    public static void calculadora(String operacion,double num1, double num2 ){
        double total;
        //hacer la operacion
        total=num1+num2;
        System.out.println("el resultado de la oepracion es: "+total);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ejercicio;

        System.out.println("Dame el ejercicio a ejecutar: ");
        ejercicio=sc.nextInt();

        do {
            switch (ejercicio) {
                case (1):
                    System.out.println("Dame la operacion: ");
                    String opera = sc.next();
                    System.out.println("Dame el primer número: ");
                    double n1 = sc.nextDouble();
                    System.out.println("Dame el segundo número: ");
                    double n2 = sc.nextDouble();
                    calculadora(opera, n1, n2);
                    break;
                case (2):
                    break;
                default:
                    System.out.println("ejercicio no válido, pulsa 0 para salir");
            }
        } while (ejercicio !=0);
    }
}