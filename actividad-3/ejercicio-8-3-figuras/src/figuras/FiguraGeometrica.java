package figuras;

/**
 * Esta clase abstracta denominada FiguraGeometrica modela una figura
 * geométrica que cuenta con un volumen y una superficie, que cada subclase
 * calcula según su tipo de figura.
 */
public abstract class FiguraGeometrica {

    private double volumen;     // Volumen de la figura (cm³)
    private double superficie;  // Superficie de la figura (cm²)

    /**
     * Método para establecer el volumen de una figura geométrica
     * @param volumen Volumen de la figura
     */
    protected void setVolumen(double volumen) {
        this.volumen = volumen;
    }

    /**
     * Método para establecer la superficie de una figura geométrica
     * @param superficie Superficie de la figura
     */
    protected void setSuperficie(double superficie) {
        this.superficie = superficie;
    }

    public double getVolumen() {
        return volumen;
    }

    public double getSuperficie() {
        return superficie;
    }

    /** Calcula el volumen según el tipo de figura. */
    public abstract double calcularVolumen();

    /** Calcula la superficie según el tipo de figura. */
    public abstract double calcularSuperficie();

    /**
     * Verifica que una medida sea un número positivo
     * @param valor Medida que se va a verificar
     * @param nombre Nombre de la medida, para el mensaje de error
     * @throws IllegalArgumentException Si la medida no es mayor que cero
     */
    protected static void validarMedida(double valor, String nombre) {
        if (!(valor > 0) || Double.isInfinite(valor)) {
            throw new IllegalArgumentException("La medida «" + nombre + "» debe ser mayor que cero.");
        }
    }
}
