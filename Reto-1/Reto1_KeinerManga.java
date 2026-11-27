package Reto1;
import java.util.Scanner;

public class Reto1_KeinerManga {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese la cantidad de datos: ");
        int n = sc.nextInt();
        
        double[] irca = new double[n];
        
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el IRCA " + (i + 1) + ": ");
            irca[i] = sc.nextDouble();
        } 
        
        double suma = 0;
        double mayor = irca[0];
        double menor = irca[0];
        
        for(int i = 0; i < irca.length; i++) {
            
            suma += irca[i];
            
            if (irca[i] > mayor) {
                mayor = irca[i];
            }
            
            if (irca[i] < menor) {
                menor = irca[i];
            }
        }
        
        double promedio = suma / n;
        
        if (promedio >= 80) {
            System.out.println("INVIABLE SANITARIAMENTE");
        } else if (promedio >= 35) {
            System.out.println("ALTO");
        } else if (promedio >= 14) {
            System.out.println("MEDIO");
        } else if (promedio >= 5) {
            System.out.println("BAJO");
        } else {
            System.out.println("Sin riesgo");
        }
        
        if (mayor >= 80) {
            System.out.println("INVIABLE SANITARIAMENTE");
        } else if (mayor >= 35) {
            System.out.println("ALTO");
        } else if (mayor >= 14) {
            System.out.println("MEDIO");
        } else if (mayor >= 5) {
            System.out.println("BAJO");
        } else {
            System.out.println("Sin riesgo");
        }
        
        if (menor >= 80) {
            System.out.println("INVIABLE SANITARIAMENTE");
        } else if (menor >= 35) {
            System.out.println("ALTO");
        } else if (menor >= 14) {
            System.out.println("MEDIO");
        } else if (menor >= 5) {
            System.out.println("BAJO");
        } else {
            System.out.println("SIN RIESGO");
        }
    } 
}