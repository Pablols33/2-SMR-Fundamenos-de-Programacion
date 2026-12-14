package Tema8.Ejemplos;

public class Ejemplo4 {
    public static void main(String[] args) {
    
    int suma = 0;                       // el acumulador se declara FUERA del for
    for (int i = 1; i <= 10; i++) {
        suma += i;                      // suma = suma + i
    }
    System.out.println("La suma es " + suma);
    }
}

