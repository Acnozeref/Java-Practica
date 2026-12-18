package tema08_arrays;

import java.util.Arrays;

// ArrayFill, ArrayToString, ArrayDeepToString.
public class ArrayUtilidades {

    public static void main(String[] args) {

        int[] numeros = {40, 10, 50, 20, 30};
        System.out.println(Arrays.toString(numeros)); // [40, 10, 50, 20, 30]

        Arrays.sort(numeros); // modifica el array original
        System.out.println(Arrays.toString(numeros)); // [10, 20, 30, 40, 50]

        // binarySearch solo es fiable sobre un array ordenado.
        System.out.println("Posicion de 40: " + Arrays.binarySearch(numeros, 40)); // 3
        int noExiste = Arrays.binarySearch(numeros, 99);
        if (noExiste >= 0) {
            System.out.println("Posicion: " + noExiste);
        } else {
            System.out.println("Numero no encontrado");
        }

        // equals compara contenido; == compararía referencias.
        System.out.println(Arrays.equals(new int[]{10, 20, 30}, new int[]{10, 20, 40})); // false
        System.out.println(Arrays.equals(numeros, numeros)); // true

        // copyOf recorta o amplía (si amplía, rellena con 0).
        System.out.println(Arrays.toString(Arrays.copyOf(numeros, 3))); // [10, 20, 30]

        // fill(array, desde, hasta, valor): "hasta" NO se incluye.
        int[] rango = {1, 2, 3, 4, 5};
        Arrays.fill(rango, 1, 4, 10);
        System.out.println(Arrays.toString(rango)); // [1, 10, 10, 10, 5]

        // Para matrices se usa deepToString.
        int[][] matriz = {{10, 20, 30}, {40, 50, 60}, {70, 80, 90}};
        System.out.println(Arrays.deepToString(matriz));
    }
}
