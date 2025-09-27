package ExposicionSwitch;

import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcion;
        String bebida = "";

        System.out.println("===== MENU =====");
        System.out.println("1. Pupusas");
        System.out.println("2. Baleadas");
        System.out.println("3. Pollo");
        System.out.println("Ingrese una opcion del 1 al 3");

        opcion = teclado.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("Opcion agregada");
                System.out.println("Desea agregarle bebida Si/No");
                bebida = teclado.nextLine();

                if ("Si".equals(bebida)){
                System.out.println("Bebida agregada");
                System.out.println("Pedido completo");
                System.out.println("-----Pedido----");
                System.out.println("1. Pupusas");
                System.out.println("2. bebida: si");
        } else{
            System.out.println("Pedido completo");
            System.out.println("----pedido-----");
            System.out.println("1. Pupusas");
            System.out.println("2. sin bedida");
        }

        break;
        case 2:
            System.out.println("Opcion agregada");
            System.out.println("Desea agregarle bebida Si/No");
            bebida = teclado.nextLine();

            if ("Si".equals(bebida)){
                System.out.println("Bebida agregada");
                System.out.println("Pedido completo");
                System.out.println("-----Pedido----");
                System.out.println("1. Baleadas");
                System.out.println("2. bebida: si");
            } else {
                System.out.println("Pedido completo");
                System.out.println("----pedido-----");
                System.out.println("1. Baleadas");
                System.out.println("2. sin bedida");
            } break;
            case 3:
                System.out.println("Opcion agregada");
                System.out.println("Desea agregarle bebida Si/No");
                bebida = teclado.nextLine();

                if ("Si".equals(bebida)){
                    System.out.println("Bebida agregada");
                    System.out.println("Pedido completo");
                    System.out.println("-----Pedido----");
                    System.out.println("1. Pollo");
                    System.out.println("2. bebida: si");
                } else {
                    System.out.println("Pedido completo");
                    System.out.println("----pedido-----");
                    System.out.println("1. Pollo");
                    System.out.println("2. sin bedida");
                }
                break;
            default:
                System.out.println("Opcion invalidad");
                break;



        }
    }
}
