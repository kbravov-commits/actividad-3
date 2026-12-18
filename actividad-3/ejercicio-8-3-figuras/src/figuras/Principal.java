package figuras;

import javax.swing.SwingUtilities;

/**
 * Esta clase define el punto de ingreso al programa de figuras geométricas.
 */
public class Principal {

    public static void main(String[] args) {
        Tema.aplicar();
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal miVentanaPrincipal = new VentanaPrincipal();
            miVentanaPrincipal.setVisible(true);
        });
    }
}
