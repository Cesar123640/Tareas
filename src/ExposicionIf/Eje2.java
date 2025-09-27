package ExposicionIf;

import javax.swing.*;

public class Eje2 {

    public static void main(String[] args) {
        int num;
        num = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero: "));
        if (num > 0) {
            System.out.println("El numero es positivo");
        } else if (num < 0) {
            System.out.println("El numero es negativo");
        }
        else {
            System.out.println("El numero es cero");

        }

    }
}
