package tema08_arrays;

import java.util.Scanner;
import java.util.Arrays;

// Pide una matriz y la analiza con métodos propios.
public class Integracion {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Cuantas filas: ");
        int filas = scanner.nextInt();
        System.out.print("Cuantas columnas: ");
        int columnas = scanner.nextInt();

        int[][] matriz = new int[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Valor [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.print("\nIngrese un numero a buscar en la matriz: ");
        int buscado = scanner.nextInt();
        scanner.close();

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Matriz: " + Arrays.deepToString(matriz));
        System.out.println("Suma total: " + sumar(matriz));
        System.out.println("Valor mayor: " + mayor(matriz));
        System.out.println("Cantidad de numeros pares: " + contarPares(matriz));
        System.out.println(buscar(matriz, buscado)
                ? "El numero " + buscado + " SI se encuentra en la matriz."
                : "El numero " + buscado + " NO se encuentra en la matriz.");
    }

    public static int sumar(int[][] matriz) {
        int suma = 0;
        for (int[] fila : matriz) {
            for (int valor : fila) suma += valor;
        }
        return suma;
    }

    public static int mayor(int[][] matriz) {
        int mayor = matriz[0][0];
        for (int[] fila : matriz) {
            for (int valor : fila) {
                if (valor > mayor) mayor = valor;
            }
        }
        return mayor;
    }

    public static int contarPares(int[][] matriz) {
        int contador = 0;
        for (int[] fila : matriz) {
            for (int valor : fila) {
                if (valor % 2 == 0) contador++;
            }
        }
        return contador;
    }

    // return true corta el método en cuanto aparece el valor.
    public static boolean buscar(int[][] matriz, int buscado) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                if (valor == buscado) return true;
            }
        }
        return false;
    }
}
