package tema08_arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayScanner {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Cuantos numeros quieres guardar: ");
        int cantidad = scanner.nextInt();
        int[] numeros = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Introduce el numero " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        System.out.print("Que numero buscas: ");
        int buscado = scanner.nextInt();
        scanner.close();

        System.out.println("Array: " + Arrays.toString(numeros));

        if (cantidad == 0) {
            System.out.println("No se introdujeron numeros");
            return;
        }

        // Todas las métricas en un único recorrido.
        int suma = 0;
        int mayor = numeros[0];
        int menor = numeros[0];
        int sumaPares = 0;
        int cantidadPares = 0;
        int mayorPar = 0;
        int positivos = 0;
        int negativos = 0;
        int ceros = 0;
        int apariciones = 0;
        for (int numero : numeros) {
            suma += numero;
            if (numero > mayor) mayor = numero;
            if (numero < menor) menor = numero;
            if (numero == buscado) apariciones++;
            if (numero > 0) positivos++;
            else if (numero < 0) negativos++;
            else ceros++;
            if (numero % 2 == 0) {
                sumaPares += numero;
                if (cantidadPares == 0 || numero > mayorPar) mayorPar = numero;
                cantidadPares++;
            }
        }

        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + (double) suma / cantidad);
        System.out.println("Mayor: " + mayor + " / Menor: " + menor);
        System.out.println(buscado + " aparece " + apariciones + " veces");
        System.out.println("Positivos: " + positivos + " / Negativos: " + negativos + " / Ceros: " + ceros);
        System.out.println("Suma de pares: " + sumaPares);

        // Dividir entre 0 pares daría NaN: se comprueba antes.
        if (cantidadPares > 0) {
            System.out.println("Cantidad de pares: " + cantidadPares);
            System.out.println("Promedio de pares: " + (double) sumaPares / cantidadPares);
            System.out.println("Mayor de los pares: " + mayorPar);
        } else {
            System.out.println("No se detecto numeros pares");
        }
    }
}
