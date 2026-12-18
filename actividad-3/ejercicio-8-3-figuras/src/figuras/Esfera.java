package figuras;

/**
 * Esta clase denominada Esfera es una subclase de FiguraGeometrica que
 * cuenta con un radio.
 */
public class Esfera extends FiguraGeometrica {

    private double radio; // Radio de la esfera (cm)

    /**
     * Constructor de la clase Esfera
     * @param radio Radio de la esfera
     */
    public Esfera(double radio) {
        validarMedida(radio, "Radio");
        this.radio = radio;
        this.setVolumen(calcularVolumen());
        this.setSuperficie(calcularSuperficie());
    }

    /** V = 4/3 · π · r³ */
    @Override
    public double calcularVolumen() {
        return 4.0 / 3.0 * Math.PI * Math.pow(radio, 3.0);
    }

    /** S = 4π · r² */
    @Override
    public double calcularSuperficie() {
        return 4.0 * Math.PI * Math.pow(radio, 2.0);
    }
}
