import javax.swing.JOptionPane;

/**
 * Pide dos números y muestra su suma, resta, multiplicación y división.
 *
 * @author Ricardo Buriticá
 */
public class OperacionesBasicas {

    public static void main(String[] args) {
        double n1 = pedirNumero("Ingrese el primer número:");
        double n2 = pedirNumero("Ingrese el segundo número:");

        String resultado = "Suma: " + (n1 + n2)
                + "\nResta: " + (n1 - n2)
                + "\nMultiplicación: " + (n1 * n2);

        // Entre cero no se puede dividir, así que se avisa en lugar de calcular.
        if (n2 == 0) {
            resultado += "\nDivisión: no se puede dividir entre cero";
        } else {
            resultado += "\nDivisión: " + (n1 / n2);
        }

        JOptionPane.showMessageDialog(null, resultado);
    }

    // Pide un número y vuelve a preguntar si lo que escriben no sirve.
    // Acepta coma o punto para los decimales. Si cancelan, el programa termina.
    static double pedirNumero(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            if (texto == null) {
                System.exit(0);
            }
            try {
                return Double.parseDouble(texto.trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                // No era un número: se muestra el aviso de abajo y se pregunta otra vez.
            }
            JOptionPane.showMessageDialog(null, "Escriba un número, por ejemplo 7 o 3,5.");
        }
    }
}
