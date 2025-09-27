package EjerciciosEnClase;

import java.util.Scanner;
import java.lang.Math;
public class CaidaLibre {

 public static void ejecutar(Scanner sc) {

     final double g = 9.8;

     System.out.println("Ingrese la velocidad inicial (m/s) ");
     double v0 = sc.nextDouble();

     System.out.println("Ingrese la altura inicial ");
     double y0 = sc.nextDouble();

     System.out.println("Ingrese el tiempo de caida ");
     double t = sc.nextDouble();

     double velocidadFinal = v0 + g * t;
     double posicionFinal = y0 + v0 * t + 0.5 * g * t * t;

     System.out.println("===== RESULTADOS =====");
     System.out.println("Velocidad final: " + velocidadFinal + " m/s");
     System.out.println("Posicion final: " + posicionFinal + " m");


 }

 }

