package Tema8.BuclesJava;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Limite positivo: ");
        int limite = sc.nextInt();
        long puerto = 2;
        while (puerto <= limite) {
            System.out.println(puerto);
            puerto += 2;
        }
        sc.close();
    }
}
