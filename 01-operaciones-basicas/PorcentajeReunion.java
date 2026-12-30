import javax.swing.JOptionPane;

/**
 * En una reunión familiar hay hombres, mujeres y niños.
 * El programa pregunta cuántos hay de cada uno y muestra los porcentajes.
 *
 * @author Ricardo Buriticá
 */
public class PorcentajeReunion {

    public static void main(String[] args) {
        int hombres = pedirCantidad("¿Cuántos hombres hay?");
        int mujeres = pedirCantidad("¿Cuántas mujeres hay?");
        int ninos = pedirCantidad("¿Cuántos niños hay?");

        // Se guarda como double para que la división no pierda los decimales.
        double total = (double) hombres + mujeres + ninos;

        if (total == 0) {
            JOptionPane.showMessageDialog(null, "No hay nadie en la reunión.");
            return;
        }

        // %.1f muestra un decimal y %% escribe el signo de porcentaje.
        JOptionPane.showMessageDialog(null, String.format(
                "Hombres: %.1f%%\nMujeres: %.1f%%\nNiños: %.1f%%",
                hombres / total * 100,
                mujeres / total * 100,
                ninos / total * 100));
    }

    // Pide una cantidad entera y vuelve a preguntar si lo que escriben no sirve.
    // Si cancelan, el programa termina.
    static int pedirCantidad(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            if (texto == null) {
                System.exit(0);
            }
            try {
                int cantidad = Integer.parseInt(texto.trim());
                if (cantidad >= 0) {
                    return cantidad;
                }
            } catch (NumberFormatException e) {
                // No era un número entero: se muestra el aviso y se pregunta otra vez.
            }
            JOptionPane.showMessageDialog(null, "Escriba un número entero, de 0 en adelante.");
        }
    }
}
