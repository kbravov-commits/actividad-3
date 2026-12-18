package figuras;

/**
 * Esta clase denominada Cilindro es una subclase de FiguraGeometrica que
 * cuenta con un radio y una altura.
 */
public class Cilindro extends FiguraGeometrica {

    private double radio;   // Radio del cilindro (cm)
    private double altura;  // Altura del cilindro (cm)

    /**
     * Constructor de la clase Cilindro
     * @param radio Radio del cilindro
     * @param altura Altura del cilindro
     */
    public Cilindro(double radio, double altura) {
        validarMedida(radio, "Radio");
        validarMedida(altura, "Altura");
        this.radio = radio;
        this.altura = altura;
        this.setVolumen(calcularVolumen());
        this.setSuperficie(calcularSuperficie());
    }

    /** V = π · r² · h */
    @Override
    public double calcularVolumen() {
        return Math.PI * altura * Math.pow(radio, 2.0);
    }

    /** S = 2π · r · h + 2π · r² */
    @Override
    public double calcularSuperficie() {
        double areaLateral = 2.0 * Math.PI * radio * altura;
        double areaBases = 2.0 * Math.PI * Math.pow(radio, 2.0);
        return areaLateral + areaBases;
    }
}
