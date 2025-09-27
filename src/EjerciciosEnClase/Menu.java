package EjerciciosEnClase;

import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("==MENU PRINCIPAL==");
            System.out.println("1. Operaciones aritmeticas");
            System.out.println("2. Tabla de multiplicar");
            System.out.println("3. Factura");
            System.out.println("4. CaidaLibre");
            System.out.println("5. salir");

            System.out.println("Elija una opcion");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    OperacionesAritmeticas.ejecutar(sc);
                    break;
                case 2:
                    TablaMultiplicar.ejecutar(sc);
                    break;
                case 3:
                    Factura.ejecutar(sc);
                    break;
                case 4:
                    CaidaLibre.ejecutar(sc);
                case 5:
                    System.out.println("Saliendo....");
                    break;
                default:
                    System.out.println("Opcion invalida");

            }
            System.out.println();
        } while (opcion != 5);

        sc.close();
    }
}