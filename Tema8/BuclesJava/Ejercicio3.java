package Tema8.BuclesJava;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Trabajos prendientes: ");
        int pendientes = sc.nextInt();
        while (pendientes > 0) {
            pendientes--;
            System.out.println("Quedan: " + pendientes);
        }
        sc.close();
    }
}
