package EjerciciosEnClase;

import java.util.Scanner;

public class TablaMultiplicar {

    public static void ejecutar(Scanner sc){

        System.out.print("Ingrese un numero para mostrar su tabla de multiplicar: ");
        int numero = sc.nextInt();

        System.out.println("Tabla de multiplicar del " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }


    }
}
