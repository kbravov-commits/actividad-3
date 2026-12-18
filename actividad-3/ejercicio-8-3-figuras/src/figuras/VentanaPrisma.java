package figuras;

import javax.swing.JFrame;

/**
 * Esta clase denominada VentanaPrisma define la ventana para ingresar
 * el largo, el ancho y la altura de un prisma rectangular y calcular su volumen y su superficie.
 */
public class VentanaPrisma extends VentanaFigura {

    /**
     * Constructor de la clase VentanaPrisma
     * @param propietario Ventana principal
     */
    public VentanaPrisma(JFrame propietario) {
        super(propietario, TipoFigura.PRISMA, new String[] {"Largo", "Ancho", "Altura"},
                "V = l · a · h", "S = 2 · (l·a + l·h + a·h)");
    }

    @Override
    protected FiguraGeometrica crearFigura(double[] valores) {
        return new Prisma(valores[0], valores[1], valores[2]);
    }
}
