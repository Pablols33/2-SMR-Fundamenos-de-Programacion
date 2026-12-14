package Tema8.Ejemplos;

public class Ejemplo5 {
    public static void main(String[] args) {
        int pares = 0;                      //contador, empieza en 0
        for (int i = 1; i <= 20; i++){
            if (i % 2 == 0){
                pares += i; //pares = pares +1
            }
        }
        System.out.println("Pares: " + pares);
    }
}