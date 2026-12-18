package figuras;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Esta clase denominada VentanaPrincipal define una interfaz gráfica con un
 * botón por cada figura geométrica. Cada botón abre la ventana de su figura.
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;  // Contenedor de los elementos gráficos
    // Botones para seleccionar una figura geométrica
    private JButton cilindro, esfera, piramide, cubo, prisma;
    // Ventanas de cada figura (se crean la primera vez que se necesitan)
    private VentanaCilindro ventanaCilindro;
    private VentanaEsfera ventanaEsfera;
    private VentanaPiramide ventanaPiramide;
    private VentanaCubo ventanaCubo;
    private VentanaPrisma ventanaPrisma;

    /**
     * Constructor de la clase VentanaPrincipal
     */
    public VentanaPrincipal() {
        inicio();
        setTitle("Figuras");
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Método que crea la ventana con sus diferentes componentes gráficos
     */
    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado("Figuras geométricas",
                "Ejercicio 8.3 · Seleccione una figura para calcular su volumen y su superficie"),
                BorderLayout.NORTH);

        cilindro = crearBotonFigura(TipoFigura.CILINDRO);
        esfera = crearBotonFigura(TipoFigura.ESFERA);
        piramide = crearBotonFigura(TipoFigura.PIRAMIDE);
        cubo = crearBotonFigura(TipoFigura.CUBO);
        prisma = crearBotonFigura(TipoFigura.PRISMA);
        JPanel botones = new JPanel(new GridLayout(1, 5, 12, 0));
        botones.setOpaque(false);
        for (JButton boton : new JButton[] {cilindro, esfera, piramide, cubo, prisma}) {
            botones.add(boton);
        }

        JLabel nota = new JLabel("Las medidas se ingresan en centímetros (cm).", SwingConstants.LEFT);
        nota.setFont(Tema.fuente(Font.PLAIN, 12.5f));
        nota.setForeground(Tema.TEXTO_SUAVE);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 12));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(18, 18, 16, 18));
        cuerpo.add(botones, BorderLayout.CENTER);
        cuerpo.add(nota, BorderLayout.SOUTH);
        contenedor.add(cuerpo, BorderLayout.CENTER);
    }

    /** Botón blanco con la imagen de la figura y su nombre debajo. */
    private JButton crearBotonFigura(TipoFigura tipo) {
        JButton boton = new JButton(tipo.getNombre(), new IconoFigura(tipo, 96));
        boton.setVerticalTextPosition(AbstractButton.BOTTOM);
        boton.setHorizontalTextPosition(AbstractButton.CENTER);
        boton.setFont(Tema.fuente(Font.BOLD, 14f));
        boton.setForeground(Tema.VERDE_OSCURO);
        boton.setBackground(Tema.BLANCO);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setFocusPainted(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Tema.BORDE, 1, true),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        boton.getModel().addChangeListener(e -> boton.setBackground(
                boton.getModel().isRollover() ? Tema.VERDE_SUAVE : Color.WHITE));
        boton.addActionListener(this);
        return boton;
    }

    /**
     * Método que gestiona los eventos generados en la ventana principal
     */
    @Override
    public void actionPerformed(ActionEvent evento) {
        VentanaFigura ventana = null;
        if (evento.getSource() == cilindro) {
            if (ventanaCilindro == null) {
                ventanaCilindro = new VentanaCilindro(this);
            }
            ventana = ventanaCilindro;
        } else if (evento.getSource() == esfera) {
            if (ventanaEsfera == null) {
                ventanaEsfera = new VentanaEsfera(this);
            }
            ventana = ventanaEsfera;
        } else if (evento.getSource() == piramide) {
            if (ventanaPiramide == null) {
                ventanaPiramide = new VentanaPiramide(this);
            }
            ventana = ventanaPiramide;
        } else if (evento.getSource() == cubo) {
            if (ventanaCubo == null) {
                ventanaCubo = new VentanaCubo(this);
            }
            ventana = ventanaCubo;
        } else if (evento.getSource() == prisma) {
            if (ventanaPrisma == null) {
                ventanaPrisma = new VentanaPrisma(this);
            }
            ventana = ventanaPrisma;
        }
        if (ventana != null) {
            if (!ventana.isVisible()) {
                ventana.setLocationRelativeTo(this);
            }
            ventana.setVisible(true);
            ventana.toFront();
        }
    }
}
