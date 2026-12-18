package tema08_arrays;

public class ArrayCalculos {

    public static void main(String[] args) {

        // 1. Acumulador: suma (con for-each da el mismo resultado que con for).
        int[] numeros = {10, 20, 30, 40, 50};
        int suma = 0;
        for (int numero : numeros) {
            suma += numero;
        }
        System.out.println("Suma de todos los numeros: " + suma); // 150

        // 2. Promedio: el cast a double evita la división entera.
        double promedio = (double) suma / numeros.length;
        System.out.println("Promedio: " + promedio); // 30.0

        // 3. Mayor y menor: se reemplaza, no se acumula.
        int[] otros = {15, 8, 42, 23, 10};
        int mayor = otros[0];
        int menor = otros[0];
        for (int numero : otros) {
            if (numero > mayor) mayor = numero;
            if (numero < menor) menor = numero;
        }
        System.out.println("Numero mayor: " + mayor); // 42
        System.out.println("Numero menor: " + menor); // 8

        // 4. Contadores: un mismo recorrido puede contar varias condiciones.
        int[] datos = {10, 20, 30, 20, 40, 20, 50};
        int veinte = 0;
        int mayores20 = 0;
        for (int numero : datos) {
            if (numero == 20) veinte++;
            if (numero > 20) mayores20++;
        }
        System.out.println("Cuantas veces se encuentra 20: " + veinte); // 3
        System.out.println("Cantidad de numeros mayores que 20: " + mayores20); // 3

        // 5. Filtro de pares: residuo 0 al dividir entre 2.
        int[] pares = {10, 15, 8, 21, 30, 7};
        int sumaPares = 0;
        for (int numero : pares) {
            if (numero % 2 == 0) sumaPares += numero;
        }
        System.out.println("Suma de numeros pares: " + sumaPares); // 48

        // 6. Dos contadores en una sola pasada (un 0 caería en el else).
        int[] mixtos = {-10, 20, -5, 30, -8, 15};
        int positivos = 0;
        int negativos = 0;
        for (int numero : mixtos) {
            if (numero > 0) {
                positivos++;
            } else {
                negativos++;
            }
        }
        System.out.println("Positivos: " + positivos + " / Negativos: " + negativos); // 3 / 3

        // 7. Bandera + break: primer elemento que cumple la condición.
        int[] sinNegativos = {10, 25, 30, 40, 50};
        boolean encontrado = false;
        int primerNegativo = 0;
        for (int numero : sinNegativos) {
            if (numero < 0) {
                primerNegativo = numero;
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            System.out.println("Primer numero negativo: " + primerNegativo);
        } else {
            System.out.println("No hay numeros negativos");
        }
    }
}
