import javax.swing.JOptionPane;

/**
 * Un arreglo es una colección de elementos del mismo tipo.
 * Cuando tiene una sola dimensión se le llama vector.
 *
 * El programa llena tres vectores y, de cada uno, muestra el promedio,
 * el mayor, cuántos pares tiene y cuánto suman sus impares.
 *
 * @author Ricardo Buriticá
 */
public class Vectores {

    public static void main(String[] args) {
        // Primera forma: se declara y después se crea.
        int[] a;
        a = new int[2];

        // Segunda forma: se declara y se crea en la misma línea.
        int[] b = new int[2];

        // Tercera forma: el usuario decide el tamaño.
        int tamano = pedirEntero("¿De qué tamaño será el vector C?");
        while (tamano < 1 || tamano > 20) {
            tamano = pedirEntero("El tamaño debe estar entre 1 y 20. ¿De qué tamaño será el vector C?");
        }
        int[] c = new int[tamano];

        leerVector("A", a);
        leerVector("B", b);
        leerVector("C", c);

        mostrarResumen("A", a);
        mostrarResumen("B", b);
        mostrarResumen("C", c);
    }

    // Llena el vector. No devuelve nada (void) porque cambia el vector que recibe.
    static void leerVector(String nombre, int[] vector) {
        for (int i = 0; i < vector.length; i++) {
            vector[i] = pedirEntero("Vector " + nombre + ": ingrese el elemento "
                    + (i + 1) + " de " + vector.length);
        }
    }

    static void mostrarResumen(String nombre, int[] vector) {
        JOptionPane.showMessageDialog(null,
                nombre + " = " + convertirATexto(vector)
                + "\nPromedio: " + calcularPromedio(vector)
                + "\nMayor: " + buscarMayor(vector)
                + "\nCantidad de pares: " + contarPares(vector)
                + "\nSuma de los impares: " + sumarImpares(vector));
    }

    static String convertirATexto(int[] vector) {
        String texto = "[";
        for (int i = 0; i < vector.length; i++) {
            if (i > 0) {
                texto += ", ";
            }
            texto += vector[i];
        }
        return texto + "]";
    }

    static double calcularPromedio(int[] vector) {
        double suma = 0;
        for (int i = 0; i < vector.length; i++) {
            suma += vector[i];
        }
        return suma / vector.length;
    }

    // Se empieza con el primero y se cambia cada vez que aparece uno más grande.
    static int buscarMayor(int[] vector) {
        int mayor = vector[0];
        for (int i = 1; i < vector.length; i++) {
            if (vector[i] > mayor) {
                mayor = vector[i];
            }
        }
        return mayor;
    }

    // Un número es par cuando al dividirlo entre 2 no sobra nada.
    static int contarPares(int[] vector) {
        int pares = 0;
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] % 2 == 0) {
                pares++;
            }
        }
        return pares;
    }

    static long sumarImpares(int[] vector) {
        long suma = 0;
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] % 2 != 0) {
                suma += vector[i];
            }
        }
        return suma;
    }

    // Pide un número entero y vuelve a preguntar si lo que escriben no sirve.
    // Si cancelan, el programa termina.
    static int pedirEntero(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            if (texto == null) {
                System.exit(0);
            }
            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Escriba un número entero, por ejemplo 12.");
            }
        }
    }
}
