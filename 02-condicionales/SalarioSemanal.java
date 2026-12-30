import javax.swing.JOptionPane;

/**
 * Calcula cuánto gana un obrero en la semana.
 * Las primeras 40 horas se pagan a $15.000 y cada hora extra, a $20.000.
 *
 * @author Ricardo Buriticá
 */
public class SalarioSemanal {

    static final double HORAS_NORMALES = 40;
    static final double VALOR_HORA = 15000;
    static final double VALOR_HORA_EXTRA = 20000;

    public static void main(String[] args) {
        // Una semana tiene 168 horas (24 x 7), por eso ese es el máximo.
        double horas = pedirNumero("¿Cuántas horas trabajó en total esta semana?", 0, 168);

        JOptionPane.showMessageDialog(null,
                String.format("Esta semana ganó $%,.0f", calcularSalario(horas)));
    }

    static double calcularSalario(double horas) {
        if (horas <= HORAS_NORMALES) {
            return horas * VALOR_HORA;
        }
        double horasExtra = horas - HORAS_NORMALES;
        return HORAS_NORMALES * VALOR_HORA + horasExtra * VALOR_HORA_EXTRA;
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
            JOptionPane.showMessageDialog(null, "Escriba las horas con un número entre 0 y 168.");
        }
    }
}
