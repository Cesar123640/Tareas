package EjerciciosEnClase;

import java.util.Scanner;

public class Factura {

    public static void ejecutar(Scanner sc){


        System.out.println("Ingrese nombre del producto ");
        String nombre = sc.next();

        System.out.println("Ingrese el precio ");
        Double precio = sc.nextDouble();

        System.out.println("Ingrese la cantidad ");
        int cantidad = sc.nextInt();

        double impuestoSV = (precio * cantidad) * 0.15;
        double totalPagar = (precio * cantidad) - impuestoSV;

        System.out.println("===== FACTURA =====");
        System.out.println("Nombre del producto: " + nombre);
        System.out.println("Precio del producto: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Impuesto 15%: " + impuestoSV);
        System.out.println("Total a pagar: " + totalPagar);
    }
}
