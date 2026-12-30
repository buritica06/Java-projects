import javax.swing.JOptionPane;

/**
 * Calcula la nota definitiva a partir de tres notas de 0 a 5.
 * Las dos primeras valen el 30 % cada una y la tercera, el 40 %.
 *
 * @author Ricardo Buriticá
 */
public class NotaDefinitiva {

    public static void main(String[] args) {
        double nota1 = pedirNumero("Digite la nota 1 (vale el 30 %):", 0, 5);
        double nota2 = pedirNumero("Digite la nota 2 (vale el 30 %):", 0, 5);
        double nota3 = pedirNumero("Digite la nota 3 (vale el 40 %):", 0, 5);

        double definitiva = nota1 * 0.3 + nota2 * 0.3 + nota3 * 0.4;

        String mensaje;
        if (definitiva < 3) {
            mensaje = "Deficiente";
        } else if (definitiva < 3.9) {
            mensaje = "Aceptable, debes mejorar";
        } else {
            mensaje = "Excelente, sigue así";
        }

        JOptionPane.showMessageDialog(null,
                String.format("Nota definitiva: %.2f\n%s", definitiva, mensaje));
    }

    // Pide un número y vuelve a preguntar si lo que escriben no sirve.
    // Acepta coma o punto para los decimales. Si cancelan, el programa termina.
    static double pedirNumero(String mensaje, double minimo, double maximo) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            if (texto == null) {
                System.exit(0);
            }
            try {
                double numero = Double.parseDouble(texto.trim().replace(',', '.'));
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            } catch (NumberFormatException e) {
                // No era un número: se muestra el aviso de abajo y se pregunta otra vez.
            }
            JOptionPane.showMessageDialog(null, "Escriba una nota entre 0 y 5, por ejemplo 3,8.");
        }
    }
}
