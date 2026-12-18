package figuras;

import javax.swing.JFrame;

/**
 * Esta clase denominada VentanaCilindro define la ventana para ingresar
 * un radio y una altura de un cilindro y calcular su volumen y su superficie.
 */
public class VentanaCilindro extends VentanaFigura {

    /**
     * Constructor de la clase VentanaCilindro
     * @param propietario Ventana principal
     */
    public VentanaCilindro(JFrame propietario) {
        super(propietario, TipoFigura.CILINDRO, new String[] {"Radio", "Altura"},
                "V = π · r² · h", "S = 2π · r · h + 2π · r²");
    }

    @Override
    protected FiguraGeometrica crearFigura(double[] valores) {
        return new Cilindro(valores[0], valores[1]);
    }
}
