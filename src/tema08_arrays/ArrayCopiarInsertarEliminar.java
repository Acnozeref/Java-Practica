package tema08_arrays;

import java.util.Arrays;

// ArrayContarIguales, ArrayCopiar, ArrayInsertar, ArrayEliminar.
public class ArrayCopiarInsertarEliminar {

    public static void main(String[] args) {

        int[] a = {10, 20, 30, 40, 50};
        int[] b = {10, 25, 30, 35, 50};

        // Comparar posición por posición (asume el mismo tamaño).
        for (int i = 0; i < a.length; i++) {
            System.out.println("Posicion " + i + ": " + (a[i] == b[i] ? "Iguales" : "Diferentes"));
        }

        // Comprobar length antes de comparar evita ArrayIndexOutOfBoundsException.
        int[] corto = {10, 25, 30};
        System.out.println("Mismo tamaño: " + (a.length == corto.length)); // false

        // Contar coincidencias: el mismo contador, aplicado a dos arrays.
        int iguales = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == b[i]) iguales++;
        }
        System.out.println("Cantidad de posiciones iguales: " + iguales); // 3

        // Copiar en orden inverso. Ojo: int[] copia = a; NO copia, comparte referencia.
        int[] invertido = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            invertido[i] = a[a.length - 1 - i];
        }
        System.out.println("Copia invertida: " + Arrays.toString(invertido)); // [50, 40, 30, 20, 10]

        // Insertar: crear un array más grande y desplazar hacia la derecha.
        int posicion = 2;
        int valor = 25;
        int[] insertado = new int[a.length + 1];
        for (int i = 0; i < a.length; i++) {
            if (i < posicion) {
                insertado[i] = a[i];
            } else if (i == posicion) {
                insertado[i] = valor;
                insertado[i + 1] = a[i];
            } else {
                insertado[i + 1] = a[i];
            }
        }
        System.out.println("Insertar: " + Arrays.toString(insertado)); // [10, 20, 25, 30, 40, 50]

        // Eliminar: crear un array más pequeño y saltarse la posición.
        int[] eliminado = new int[a.length - 1];
        for (int i = 0; i < a.length; i++) {
            if (i < posicion) {
                eliminado[i] = a[i];
            } else if (i > posicion) {
                eliminado[i - 1] = a[i];
            }
        }
        System.out.println("Eliminar: " + Arrays.toString(eliminado)); // [10, 20, 40, 50]
    }
}
