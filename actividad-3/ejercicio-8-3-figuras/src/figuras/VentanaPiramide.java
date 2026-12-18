package figuras;

import javax.swing.JFrame;

/**
 * Esta clase denominada VentanaPiramide define la ventana para ingresar
 * la base, la altura y el apotema de una pirámide de base cuadrada y calcular su volumen y su superficie.
 */
public class VentanaPiramide extends VentanaFigura {

    /**
     * Constructor de la clase VentanaPiramide
     * @param propietario Ventana principal
     */
    public VentanaPiramide(JFrame propietario) {
        super(propietario, TipoFigura.PIRAMIDE, new String[] {"Base", "Altura", "Apotema"},
                "V = b² · h / 3", "S = b² + 2 · b · a");
    }

    @Override
    protected FiguraGeometrica crearFigura(double[] valores) {
        return new Piramide(valores[0], valores[1], valores[2]);
    }
}
