package figuras;

import javax.swing.JFrame;

/**
 * Esta clase denominada VentanaCubo define la ventana para ingresar
 * el lado de un cubo y calcular su volumen y su superficie.
 */
public class VentanaCubo extends VentanaFigura {

    /**
     * Constructor de la clase VentanaCubo
     * @param propietario Ventana principal
     */
    public VentanaCubo(JFrame propietario) {
        super(propietario, TipoFigura.CUBO, new String[] {"Lado"},
                "V = l³", "S = 6 · l²");
    }

    @Override
    protected FiguraGeometrica crearFigura(double[] valores) {
        return new Cubo(valores[0]);
    }
}
