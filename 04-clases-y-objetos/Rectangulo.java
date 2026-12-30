/**
 * Representa un rectángulo a partir de sus dos lados.
 *
 * @author Ricardo Buriticá
 */
public class Rectangulo {

    // Son privados: desde afuera solo se cambian con setLados.
    private double lado1;
    private double lado2;

    // Constructor por defecto: crea el rectángulo con los lados en cero.
    public Rectangulo() {
    }

    // Constructor alternativo: crea el rectángulo con sus medidas.
    public Rectangulo(double lado1, double lado2) {
        setLados(lado1, lado2);
    }

    // Método modificador: cambia los datos del objeto.
    public final void setLados(double lado1, double lado2) {
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    // Métodos analizadores: calculan algo sin cambiar el objeto.

    public double getArea() {
        return lado1 * lado2;
    }

    public double getPerimetro() {
        return 2 * lado1 + 2 * lado2;
    }

    // La diagonal parte el rectángulo en dos triángulos rectángulos.
    // Es la hipotenusa de cada uno, así que sirve el teorema de Pitágoras.
    public double getDiagonal() {
        return Math.sqrt(Math.pow(lado1, 2) + Math.pow(lado2, 2));
    }
}
