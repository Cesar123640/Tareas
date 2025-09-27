package ExposicionSwitch;

import javax.swing.*;

public class Ejercicio3 {

    public static void main(String[] args) {

        float numero1 = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el num1:  "));
        float numero2 = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el num2:  "));
        int operacion = Integer.parseInt(JOptionPane.showInputDialog("Opreciones matematicas \n1 suma\n2 resta\n3 multiplicacion\n4 divison"));
        switch (operacion) {
            case 1:
                JOptionPane.showMessageDialog(null, "El resultado es = " + (numero1 + numero2));
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "El resultado es = " + (numero1 - numero2));
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "El resultado es = " + (numero1 * numero2));
                break;
            case 4:
                JOptionPane.showMessageDialog(null, "El resultado es = " + (numero1 / numero2));
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opcion invalida");
        }

    }
}
