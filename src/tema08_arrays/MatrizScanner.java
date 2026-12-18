package tema08_arrays;

import java.util.Scanner;

public class MatrizScanner {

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
        System.out.print("Que numero buscas: ");
        int buscado = scanner.nextInt();
        scanner.close();

        System.out.println("\nMatriz:");
        imprimir(matriz);

        // Totales: suma, pares, promedio, mayor, menor y conteo de signos.
        int suma = 0;
        int sumaPares = 0;
        int positivos = 0;
        int negativos = 0;
        int ceros = 0;
        int mayor = matriz[0][0];
        int menor = matriz[0][0];
        for (int[] fila : matriz) {
            for (int valor : fila) {
                suma += valor;
                if (valor % 2 == 0) sumaPares += valor;
                if (valor > 0) positivos++;
                else if (valor < 0) negativos++;
                else ceros++;
                if (valor > mayor) mayor = valor;
                if (valor < menor) menor = valor;
            }
        }
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + (double) suma / (filas * columnas));
        System.out.println("Suma de pares: " + sumaPares);
        System.out.println("Mayor: " + mayor + " / Menor: " + menor);
        System.out.println("Positivos: " + positivos + " / Negativos: " + negativos + " / Ceros: " + ceros);

        // Por filas: suma, mayor y menor de cada fila.
        for (int i = 0; i < filas; i++) {
            int sumaFila = 0;
            int mayorFila = matriz[i][0];
            int menorFila = matriz[i][0];
            for (int j = 0; j < columnas; j++) {
                sumaFila += matriz[i][j];
                if (matriz[i][j] > mayorFila) mayorFila = matriz[i][j];
                if (matriz[i][j] < menorFila) menorFila = matriz[i][j];
            }
            System.out.println("Fila " + i + " -> suma: " + sumaFila
                    + ", mayor: " + mayorFila + ", menor: " + menorFila);
        }

        // Por columnas: suma, mayor y menor de cada columna.
        for (int j = 0; j < columnas; j++) {
            int sumaColumna = 0;
            int mayorColumna = matriz[0][j];
            int menorColumna = matriz[0][j];
            for (int i = 0; i < filas; i++) {
                sumaColumna += matriz[i][j];
                if (matriz[i][j] > mayorColumna) mayorColumna = matriz[i][j];
                if (matriz[i][j] < menorColumna) menorColumna = matriz[i][j];
            }
            System.out.println("Columna " + j + " -> suma: " + sumaColumna
                    + ", mayor: " + mayorColumna + ", menor: " + menorColumna);
        }

        // Búsqueda con posición y conteo de apariciones.
        int[] posicion = buscar(matriz, buscado);
        if (posicion[0] != -1) {
            System.out.println("Numero encontrado. Fila: " + posicion[0] + ", columna: " + posicion[1]);
        } else {
            System.out.println("Numero no encontrado.");
        }
        System.out.println("Veces que aparece " + buscado + ": " + contar(matriz, buscado));
    }

    private static void imprimir(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }

    private static int[] buscar(int[][] matriz, int buscado) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == buscado) return new int[]{i, j};
            }
        }
        return new int[]{-1, -1};
    }

    private static int contar(int[][] matriz, int buscado) {
        int veces = 0;
        for (int[] fila : matriz) {
            for (int valor : fila) {
                if (valor == buscado) veces++;
            }
        }
        return veces;
    }
}
