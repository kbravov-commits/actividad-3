package figuras;

/**
 * Esta clase denominada Prisma es una subclase de FiguraGeometrica que
 * modela un prisma rectangular con un largo, un ancho y una altura.
 */
public class Prisma extends FiguraGeometrica {

    private double largo;   // Largo de la base (cm)
    private double ancho;   // Ancho de la base (cm)
    private double altura;  // Altura del prisma (cm)

    /**
     * Constructor de la clase Prisma
     * @param largo Largo de la base
     * @param ancho Ancho de la base
     * @param altura Altura del prisma
     */
    public Prisma(double largo, double ancho, double altura) {
        validarMedida(largo, "Largo");
        validarMedida(ancho, "Ancho");
        validarMedida(altura, "Altura");
        this.largo = largo;
        this.ancho = ancho;
        this.altura = altura;
        this.setVolumen(calcularVolumen());
        this.setSuperficie(calcularSuperficie());
    }

    /** V = l · a · h */
    @Override
    public double calcularVolumen() {
        return largo * ancho * altura;
    }

    /** S = 2 · (l · a + l · h + a · h) */
    @Override
    public double calcularSuperficie() {
        return 2.0 * (largo * ancho + largo * altura + ancho * altura);
    }
}
