package figuras;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

/**
 * Esta clase abstracta denominada VentanaFigura define la ventana común
 * para ingresar las medidas de una figura y calcular su volumen y su
 * superficie. Cada subclase indica qué medidas pide y qué figura crea.
 */
public abstract class VentanaFigura extends JDialog implements ActionListener {

    private static final DecimalFormat FORMATO =
            new DecimalFormat("#,##0.00", new DecimalFormatSymbols(Tema.COLOMBIA));

    private final TipoFigura tipo;          // Figura de la ventana
    private final String[] medidas;         // Nombres de las medidas que se piden
    private Container contenedor;           // Contenedor de los elementos gráficos
    private JTextField[] campos;            // Campos de texto de las medidas
    private JButton calcular, limpiar;      // Botones de la ventana
    private JLabel volumen, superficie;     // Resultados

    /**
     * Constructor de la clase VentanaFigura
     * @param propietario Ventana principal
     * @param tipo Figura de la ventana
     * @param medidas Nombres de las medidas, en orden
     * @param formulaVolumen Fórmula del volumen, para mostrarla
     * @param formulaSuperficie Fórmula de la superficie, para mostrarla
     */
    protected VentanaFigura(JFrame propietario, TipoFigura tipo, String[] medidas,
                            String formulaVolumen, String formulaSuperficie) {
        super(propietario, tipo.getNombre(), false);
        this.tipo = tipo;
        this.medidas = medidas;
        inicio(formulaVolumen, formulaSuperficie);
        setResizable(false);
        pack();
        setDefaultCloseOperation(JDialog.HIDE_ON_CLOSE);
    }

    /**
     * Crea la figura con las medidas leídas de los campos
     * @param valores Medidas en el mismo orden de los campos
     * @return La figura con su volumen y superficie calculados
     */
    protected abstract FiguraGeometrica crearFigura(double[] valores);

    /**
     * Método que crea la ventana con sus diferentes componentes gráficos
     */
    private void inicio(String formulaVolumen, String formulaSuperficie) {
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado(tipo.getNombre(),
                "Ingrese las medidas en centímetros"), BorderLayout.NORTH);

        JPanel cuerpo = new JPanel(new BorderLayout(14, 0));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        cuerpo.add(crearPanelImagen(formulaVolumen, formulaSuperficie), BorderLayout.WEST);
        JPanel derecha = new JPanel(new BorderLayout(0, 14));
        derecha.setOpaque(false);
        derecha.add(crearPanelMedidas(), BorderLayout.CENTER);
        derecha.add(crearPanelResultados(), BorderLayout.SOUTH);
        cuerpo.add(derecha, BorderLayout.CENTER);
        contenedor.add(cuerpo, BorderLayout.CENTER);
        getRootPane().setDefaultButton(calcular);
    }

    private JComponent crearPanelImagen(String formulaVolumen, String formulaSuperficie) {
        JLabel imagen = new JLabel(new IconoFigura(tipo, 170));
        imagen.setAlignmentX(0.5f);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.add(imagen);
        for (String formula : new String[] {formulaVolumen, formulaSuperficie}) {
            JLabel lbl = new JLabel(formula, SwingConstants.CENTER);
            lbl.setFont(new Font(Font.SERIF, Font.ITALIC, 15));
            lbl.setForeground(Tema.TEXTO);
            lbl.setAlignmentX(0.5f);
            lbl.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));
            panel.add(lbl);
        }
        return Tema.crearTarjeta(null, panel);
    }

    private JComponent crearPanelMedidas() {
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(0, 0, 8, 10);
        c.anchor = GridBagConstraints.WEST;
        campos = new JTextField[medidas.length];
        for (int i = 0; i < medidas.length; i++) {
            campos[i] = new JTextField(9);
            Tema.estilizarCampo(campos[i]);
            c.gridy = i;
            c.gridx = 0;
            c.weightx = 0;
            c.fill = GridBagConstraints.NONE;
            formulario.add(Tema.crearEtiqueta(medidas[i] + " (cm):"), c);
            c.gridx = 1;
            c.weightx = 1;
            c.fill = GridBagConstraints.HORIZONTAL;
            formulario.add(campos[i], c);
        }
        calcular = Tema.crearBoton("Calcular", Tema.VERDE);
        limpiar = Tema.crearBoton("Limpiar", Tema.GRIS);
        calcular.addActionListener(this);
        limpiar.addActionListener(this);
        JPanel botones = new JPanel(new GridLayout(1, 2, 10, 0));
        botones.setOpaque(false);
        botones.add(calcular);
        botones.add(limpiar);
        c.gridy = medidas.length;
        c.gridx = 0;
        c.gridwidth = 2;
        c.insets = new Insets(6, 0, 0, 0);
        formulario.add(botones, c);
        return Tema.crearTarjeta("Medidas", formulario);
    }

    private JComponent crearPanelResultados() {
        volumen = new JLabel();
        superficie = new JLabel();
        JPanel resultados = new JPanel(new GridLayout(1, 2, 10, 0));
        resultados.setOpaque(false);
        resultados.add(crearResultado("Volumen (cm³)", volumen));
        resultados.add(crearResultado("Superficie (cm²)", superficie));
        volumen.setText("—");
        superficie.setText("—");
        return resultados;
    }

    private JPanel crearResultado(String titulo, JLabel valor) {
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(Tema.fuente(Font.PLAIN, 13f));
        lblTitulo.setForeground(Tema.TEXTO_SUAVE);
        valor.setFont(Tema.fuente(Font.BOLD, 22f));
        valor.setForeground(Tema.VERDE_OSCURO);
        JPanel recuadro = new JPanel();
        recuadro.setLayout(new BoxLayout(recuadro, BoxLayout.Y_AXIS));
        recuadro.setBackground(Tema.BLANCO);
        recuadro.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Tema.BORDE, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        recuadro.add(lblTitulo);
        recuadro.add(valor);
        recuadro.setPreferredSize(new Dimension(150, 66));
        return recuadro;
    }

    /**
     * Método que gestiona los eventos generados en la ventana de la figura
     */
    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == calcular) {
            calcularFigura();
        } else if (evento.getSource() == limpiar) {
            for (JTextField campo : campos) {
                campo.setText("");
            }
            volumen.setText("—");
            superficie.setText("—");
            campos[0].requestFocusInWindow();
        }
    }

    /**
     * Lee las medidas, crea la figura y muestra su volumen y superficie. Si un
     * campo está vacío, no es numérico o la medida no es válida, se muestra un
     * mensaje de error.
     */
    private void calcularFigura() {
        try {
            FiguraGeometrica figura = crearFigura(leerMedidas());
            volumen.setText(FORMATO.format(figura.getVolumen()));
            superficie.setText(FORMATO.format(figura.getSuperficie()));
        } catch (IllegalArgumentException e) {
            volumen.setText("—");
            superficie.setText("—");
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Convierte el texto de cada campo en número. Acepta coma o punto decimal.
     * @return Las medidas en el orden de los campos
     * @throws IllegalArgumentException Si un campo está vacío o no es numérico
     */
    private double[] leerMedidas() {
        double[] valores = new double[campos.length];
        for (int i = 0; i < campos.length; i++) {
            String texto = campos[i].getText().trim();
            if (texto.isEmpty()) {
                campos[i].requestFocusInWindow();
                throw new IllegalArgumentException("Campo nulo: falta el valor de «" + medidas[i] + "».");
            }
            if (!texto.matches("-?\\d+([.,]\\d+)?")) {
                campos[i].requestFocusInWindow();
                campos[i].selectAll();
                throw new IllegalArgumentException("Error en formato de número: «" + texto
                        + "» no es un valor válido para «" + medidas[i] + "».");
            }
            valores[i] = Double.parseDouble(texto.replace(',', '.'));
        }
        return valores;
    }
}
