package tema08_arrays;

import java.util.Arrays;

public class MatrizBasica {

    public static void main(String[] args) {

        int[][] matriz = {{10, 20, 30}, {40, 50, 60}, {70, 80, 90}};

        // Acceso: matriz[fila][columna]. filas = matriz.length,
        // columnas = matriz[fila].length (no matriz.length).
        System.out.println("Elemento [1][1]: " + matriz[1][1]); // 50

        // Un solo recorrido anidado calcula todo lo que antes hacían 7 clases.
        int suma = 0;
        int mayor = matriz[0][0];
        int menor = matriz[0][0];
        int pares = 0;
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                int valor = matriz[fila][columna];
                suma += valor;
                if (valor > mayor) mayor = valor;
                if (valor < menor) menor = valor;
                if (valor % 2 == 0) pares++;
                System.out.print(valor + " ");
            }
            System.out.println();
        }
        System.out.println("Suma: " + suma); // 450
        System.out.println("Mayor: " + mayor + " / Menor: " + menor + " / Pares: " + pares);
        System.out.println("Promedio: " + (double) suma / (matriz.length * matriz[0].length)); // 50.0

        // Búsqueda: break del bucle interior + condición en el exterior.
        int buscado = 60;
        boolean encontrado = false;
        for (int fila = 0; fila < matriz.length && !encontrado; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                if (matriz[fila][columna] == buscado) {
                    encontrado = true;
                    System.out.println("Encontrado en [" + fila + "][" + columna + "]");
                    break;
                }
            }
        }
        if (!encontrado) System.out.println("No encontrado");

        // Crear con new: se rellena con un contador que sube en cada celda.
        int[][] nuevo = new int[4][5];
        int numero = 1;
        for (int i = 0; i < nuevo.length; i++) {
            for (int j = 0; j < nuevo[i].length; j++) {
                nuevo[i][j] = numero++;
            }
        }
        System.out.println(Arrays.deepToString(nuevo));

        // Matriz irregular: cada fila se crea con su propio tamaño.
        int[][] irregular = new int[4][];
        irregular[0] = new int[2];
        irregular[1] = new int[3];
        irregular[2] = new int[1];
        irregular[3] = new int[4];
        int valor = 10;
        for (int i = 0; i < irregular.length; i++) {
            for (int j = 0; j < irregular[i].length; j++) {
                irregular[i][j] = valor;
                valor += 10;
            }
        }
        System.out.println(Arrays.deepToString(irregular)); // [[10, 20], [30, 40, 50], [60], [70, 80, 90, 100]]
    }
}
