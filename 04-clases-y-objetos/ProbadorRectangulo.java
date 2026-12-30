import javax.swing.JOptionPane;

/**
 * Prueba la clase Rectangulo: pide los lados y muestra los resultados.
 *
 * @author Ricardo Buriticá
 */
public class ProbadorRectangulo {

    public static void main(String[] args) {
        double lado1 = pedirMedida("Ingrese el lado 1:");
        double lado2 = pedirMedida("Ingrese el lado 2:");

        Rectangulo rectangulo = new Rectangulo(lado1, lado2);

        JOptionPane.showMessageDialog(null,
                "Área: " + rectangulo.getArea()
                + "\nPerímetro: " + rectangulo.getPerimetro()
                + "\nDiagonal: " + rectangulo.getDiagonal());
    }

    // Pide una medida y vuelve a preguntar si lo que escriben no sirve.
    // Acepta coma o punto para los decimales. Si cancelan, el programa termina.
    static double pedirMedida(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            if (texto == null) {
                System.exit(0);
            }
            try {
                double medida = Double.parseDouble(texto.trim().replace(',', '.'));
                if (medida > 0) {
                    return medida;
                }
            } catch (NumberFormatException e) {
                // No era un número: se muestra el aviso de abajo y se pregunta otra vez.
            }
            JOptionPane.showMessageDialog(null, "Escriba una medida mayor que cero, por ejemplo 4 o 2,5.");
        }
    }
}
