package figuras;

/**
 * Esta clase denominada Cubo es una subclase de FiguraGeometrica que
 * cuenta con un lado.
 */
public class Cubo extends FiguraGeometrica {

    private double lado; // Lado del cubo (cm)

    /**
     * Constructor de la clase Cubo
     * @param lado Lado del cubo
     */
    public Cubo(double lado) {
        validarMedida(lado, "Lado");
        this.lado = lado;
        this.setVolumen(calcularVolumen());
        this.setSuperficie(calcularSuperficie());
    }

    /** V = l³ */
    @Override
    public double calcularVolumen() {
        return Math.pow(lado, 3.0);
    }

    /** S = 6 · l² */
    @Override
    public double calcularSuperficie() {
        return 6.0 * Math.pow(lado, 2.0);
    }
}
