package ExposicionIf;

import javax.swing.*;

public class Eje1 {
    public static void main(String[] args) {

        // ejercicio#1
        int num = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero: "));
        if (num >= 10) {
            System.out.println("es mayor que 10 ");
        }

        // ejercicio#2
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su edad: "));
        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        } else {
            System.out.println("Es menor de edad");
        }

//ejercicio#3
        String name;
        name = JOptionPane.showInputDialog("Ingrese su nombre: ");
        if (name.equals("Hola")) {
            System.out.println("La palabra es correcta");
        }
    }


    }

