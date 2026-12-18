package tema08_arrays;

import java.util.Arrays;

public class ArrayBasico {

    public static void main(String[] args) {

        // Declaración + inicialización con llaves. Índices: 0 ... length - 1.
        int[] numeros = {10, 20, 30, 40, 50};
        String[] nombres = {"Kevin", "Ana", "Luis", "Pedro"};

        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }
        for (String nombre : nombres) { // for-each: recorre valores sin índice
            System.out.println(nombre);
        }

        // new tipo[tamaño] rellena con valores por defecto.
        int[] ceros = new int[3];           // [0, 0, 0]
        double[] decimales = new double[2]; // [0.0, 0.0]
        boolean[] flags = new boolean[2];   // [false, false]
        String[] textos = new String[2];    // [null, null]
        System.out.println(Arrays.toString(ceros));

        // Recorrido inverso: desde length - 1 hasta 0.
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.println(numeros[i]);
        }
    }
}
