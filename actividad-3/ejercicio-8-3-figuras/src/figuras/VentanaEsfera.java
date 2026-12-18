package figuras;

import javax.swing.JFrame;

/**
 * Esta clase denominada VentanaEsfera define la ventana para ingresar
 * un radio de una esfera y calcular su volumen y su superficie.
 */
public class VentanaEsfera extends VentanaFigura {

    /**
     * Constructor de la clase VentanaEsfera
     * @param propietario Ventana principal
     */
    public VentanaEsfera(JFrame propietario) {
        super(propietario, TipoFigura.ESFERA, new String[] {"Radio"},
                "V = 4/3 · π · r³", "S = 4π · r²");
    }

    @Override
    protected FiguraGeometrica crearFigura(double[] valores) {
        return new Esfera(valores[0]);
    }
}
