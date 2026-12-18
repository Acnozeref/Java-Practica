# Tema 08 — Arrays (versión comprimida)

Consulta rápida del tema Arrays. **10 clases en lugar de 71**: cada patrón aparece una sola vez. El material original sigue intacto en [`../src/tema08_arrays`](../src/tema08_arrays) y [`../Conceptos/tema08_arrays.md`](../Conceptos/tema08_arrays.md).

> Los archivos de esta carpeta **no tienen `package`**: se compilan juntos y se ejecutan por nombre de clase.

## Cómo ejecutar

```bash
# desde la raíz del repositorio
javac -d out Prueba/*.java

java -cp out ArrayBasico
java -cp out ArrayCalculos
java -cp out ArrayBusqueda
java -cp out ArrayUtilidades
java -cp out ArrayCopiarInsertarEliminar
java -cp out ArrayMetodos
java -cp out MatrizBasica
java -cp out MatrizScanner      # interactiva
java -cp out ArrayScanner       # interactiva
java -cp out Integracion        # interactiva
```

## 1. Conceptos clave

| Concepto | Idea |
|---|---|
| Array | Tamaño **fijo**, mismos tipos, índices desde `0`. |
| Declarar | `tipo[] nombre;` · `{10, 20}` · `new tipo[tamaño]`. |
| `length` | Cantidad de elementos; `length` **no** es un índice válido. |
| Valores por defecto | `0`, `0.0`, `false`, `null`. |
| `for` vs `for-each` | `for` da el índice y permite modificar; `for-each` solo da el valor. |
| Acumulador | `suma += valor` para sumar; contador: `veces++`. |
| Mayor / menor | Empezar con `array[0]` y **reemplazar**, no acumular. |
| Búsqueda lineal | Bandera `boolean`; posición `-1` si no existe; `break` al primero. |
| `String` | Comparar con `.equals()`, nunca con `==`. |
| Tamaño fijo | Insertar/eliminar exige crear otro array. |
| Matriz | `matriz.length` = filas; `matriz[i].length` = columnas de esa fila. |
| `java.util.Arrays` | `toString`, `deepToString`, `sort`, `binarySearch`, `equals`, `copyOf`, `fill`. |
| Promedio | `(double) suma / cantidad` para no perder decimales. |

## 2. Los 10 patrones

| Patrón | Archivo |
|---|---|
| Declarar, recorrer, valores por defecto, inverso | `ArrayBasico.java` |
| Suma, promedio, mayor, menor, contar, pares, bandera | `ArrayCalculos.java` |
| Buscar, posición, `String.equals`, conteo de repeticiones | `ArrayBusqueda.java` |
| Utilidades de `Arrays` (`toString/sort/binarySearch/equals/copyOf/fill`) | `ArrayUtilidades.java` |
| Comparar, copiar inverso, insertar, eliminar | `ArrayCopiarInsertarEliminar.java` |
| Arrays y matrices como parámetros de métodos | `ArrayMetodos.java` |
| Matrices con datos fijos, nueva matriz e irregular | `MatrizBasica.java` |
| Matrices con `Scanner` (totales, por fila/columna, búsqueda) | `MatrizScanner.java` |
| Arrays 1D con `Scanner` (métricas en una pasada) | `ArrayScanner.java` |
| Proyecto integrador (leer matriz y analizar con métodos) | `Integracion.java` |

### Fragmentos clave

```java
int suma = 0;                                  // acumulador
for (int numero : numeros) suma += numero;
double promedio = (double) suma / numeros.length;

int posicion = -1;                             // centinela
for (int i = 0; i < numeros.length; i++)
    if (numeros[i] == buscado) { posicion = i; break; }

if (nombre.equals(buscar)) { ... }             // String: .equals()

for (int f = 0; f < m.length; f++)             // matrices: dos bucles
    for (int c = 0; c < m[f].length; c++) ...

Arrays.fill(a, 1, 4, 10);                      // 1 incluido, 4 excluido
```
