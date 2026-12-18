package tema08_arrays;

// ArrayStringPosicion, ArrayStringContar.
public class ArrayBusqueda {

    public static void main(String[] args) {

        int[] numeros = {10, 20, 30, 40, 50};

        // Bandera sin break: recorre todo aunque ya encontró el valor.
        boolean encontrado = false;
        for (int numero : numeros) {
            if (numero == 30) encontrado = true;
        }
        System.out.println("Encontrado: " + encontrado); // true

        // Bandera con break: se detiene en la primera coincidencia.
        int buscado = 99;
        encontrado = false;
        for (int numero : numeros) {
            if (numero == buscado) {
                encontrado = true;
                break;
            }
        }
        System.out.println("Encontrado: " + encontrado); // false

        // Posición: hace falta el índice, por eso se usa for clásico.
        // -1 es el centinela que significa "no está".
        int posicion = -1;
        int[] conRepetidos = {10, 20, 30, 40, 30};
        for (int i = 0; i < conRepetidos.length; i++) {
            if (conRepetidos[i] == 30) {
                posicion = i;
                break; // primera aparición
            }
        }
        System.out.println("Resultado indice : " + posicion); // 2

        // String: .equals() compara contenido, nunca ==.
        String[] nombres = {"Kevin", "Ana", "Luis", "Pedro", "Maria"};
        boolean nombreEncontrado = false;
        int posicionNombre = -1;
        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equals("Luis")) {
                nombreEncontrado = true;
                posicionNombre = i;
                break;
            }
        }
        System.out.println("Nombre encontrado: " + nombreEncontrado); // true
        System.out.println("Nombre encontrado en la posicion: " + posicionNombre); // 2

        // Contar repeticiones: sin break, se recorre todo el array.
        String[] repetidos = {"Kevin", "Ana", "Luis", "Kevin", "Pedro", "Kevin"};
        int veces = 0;
        for (String nombre : repetidos) {
            if (nombre.equals("Kevin")) veces++;
        }
        System.out.println("El nombre aparece " + veces + " veces"); // 3
    }
}
