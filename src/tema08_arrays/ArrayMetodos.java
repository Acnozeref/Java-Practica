package tema08_arrays;

public class ArrayMetodos {

    // Un array de una dimensión como parámetro; se recorre con for-each.
    public static int contarPares(int[] numeros) {
        int contador = 0;
        for (int numero : numeros) {
            if (numero % 2 == 0) contador++;
        }
        return contador;
    }

    // Una matriz como parámetro: dos bucles anidados y return.
    public static int sumarMatriz(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                suma += matriz[i][j];
            }
        }
        return suma;
    }

    // Sobrecarga: mismo nombre, parámetro distinto (int[][] en vez de int[]).
    public static int contarPares(int[][] matriz) {
        int contador = 0;
        for (int[] fila : matriz) {
            for (int numero : fila) {
                if (numero % 2 == 0) contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {

        int[] numeros = {10, 15, 20, 7, 8, 11};
        int[][] matriz = {{10, 15, 20}, {7, 8, 11}, {30, 41, 50}};
        int[][] completa = {{10, 20, 30}, {40, 50, 60}, {70, 80, 90}};

        System.out.println("Cantidad de pares: " + contarPares(numeros)); // 3
        System.out.println("La suma es: " + sumarMatriz(completa)); // 450
        System.out.println("Cantidad de pares en la matriz: " + contarPares(matriz)); // 5
    }
}
