package figuras;

/**
 * Esta clase denominada Piramide es una subclase de FiguraGeometrica que
 * modela una pirámide de base cuadrada con una base (lado), una altura y un
 * apotema (altura de cada cara triangular).
 */
public class Piramide extends FiguraGeometrica {

    private double base;     // Lado de la base cuadrada (cm)
    private double altura;   // Altura de la pirámide (cm)
    private double apotema;  // Apotema de las caras laterales (cm)

    /**
     * Constructor de la clase Piramide
     * @param base Lado de la base cuadrada
     * @param altura Altura de la pirámide
     * @param apotema Apotema de las caras laterales
     * @throws IllegalArgumentException Si una medida no es positiva o si el
     * apotema no es mayor que la altura y que la mitad de la base
     */
    public Piramide(double base, double altura, double apotema) {
        validarMedida(base, "Base");
        validarMedida(altura, "Altura");
        validarMedida(apotema, "Apotema");
        if (apotema <= altura || apotema <= base / 2.0) {
            throw new IllegalArgumentException(
                    "El apotema debe ser mayor que la altura y que la mitad de la base.");
        }
        this.base = base;
        this.altura = altura;
        this.apotema = apotema;
        this.setVolumen(calcularVolumen());
        this.setSuperficie(calcularSuperficie());
    }

    /** V = b² · h / 3 */
    @Override
    public double calcularVolumen() {
        return Math.pow(base, 2.0) * altura / 3.0;
    }

    /** S = b² + 2 · b · a (base más cuatro caras triangulares) */
    @Override
    public double calcularSuperficie() {
        double areaBase = Math.pow(base, 2.0);
        double areaLados = 2.0 * base * apotema;
        return areaBase + areaLados;
    }
}
