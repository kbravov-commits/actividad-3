package notas;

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
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Esta clase denominada VentanaPrincipal define una interfaz gráfica que
 * permite ingresar cinco notas y calcular su promedio, desviación estándar,
 * nota mayor y nota menor. Genera mensajes de alerta cuando falta una nota
 * o cuando un dato no es numérico.
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    private static final DecimalFormat FORMATO_DOS =
            new DecimalFormat("0.00", new DecimalFormatSymbols(Tema.COLOMBIA));
    private static final DecimalFormat FORMATO_NOTA =
            new DecimalFormat("0.0#", new DecimalFormatSymbols(Tema.COLOMBIA));

    private Container contenedor;          // Contenedor de los elementos gráficos
    private JTextField[] camposNotas;      // Campos de ingreso de cada nota
    private JButton calcular, limpiar;     // Botones para calcular y borrar las notas
    private JLabel promedio, desviacion, mayor, menor; // Etiquetas de los resultados

    /**
     * Constructor de la clase VentanaPrincipal
     */
    public VentanaPrincipal() {
        inicio();
        setTitle("Notas");
        setSize(500, 640);
        setMinimumSize(new Dimension(460, 620));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Método que crea la ventana con sus diferentes componentes gráficos
     */
    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado("Notas del estudiante",
                "Ejercicio 8.2 · Promedio, desviación estándar, nota mayor y nota menor"),
                BorderLayout.NORTH);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 14));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        cuerpo.add(crearPanelNotas(), BorderLayout.CENTER);
        cuerpo.add(crearPanelResultados(), BorderLayout.SOUTH);
        contenedor.add(cuerpo, BorderLayout.CENTER);
        getRootPane().setDefaultButton(calcular);
    }

    private JComponent crearPanelNotas() {
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(0, 0, 8, 10);
        c.anchor = GridBagConstraints.WEST;

        camposNotas = new JTextField[Notas.CANTIDAD_NOTAS];
        for (int i = 0; i < camposNotas.length; i++) {
            camposNotas[i] = new JTextField();
            Tema.estilizarCampo(camposNotas[i]);
            c.gridy = i;
            c.gridx = 0;
            c.weightx = 0;
            c.fill = GridBagConstraints.NONE;
            formulario.add(Tema.crearEtiqueta("Nota " + (i + 1) + ":"), c);
            c.gridx = 1;
            c.weightx = 1;
            c.fill = GridBagConstraints.HORIZONTAL;
            formulario.add(camposNotas[i], c);
        }

        calcular = Tema.crearBoton("Calcular", Tema.VERDE);
        limpiar = Tema.crearBoton("Limpiar", Tema.GRIS);
        calcular.addActionListener(this);
        limpiar.addActionListener(this);
        JPanel botones = new JPanel(new GridLayout(1, 2, 10, 0));
        botones.setOpaque(false);
        botones.add(calcular);
        botones.add(limpiar);
        c.gridy = camposNotas.length;
        c.gridx = 0;
        c.gridwidth = 2;
        c.insets = new Insets(6, 0, 0, 0);
        formulario.add(botones, c);

        return Tema.crearTarjeta("Ingrese las cinco notas (de 0,0 a 5,0)", formulario);
    }

    private JComponent crearPanelResultados() {
        promedio = new JLabel();
        desviacion = new JLabel();
        mayor = new JLabel();
        menor = new JLabel();
        JPanel resultados = new JPanel(new GridLayout(2, 2, 10, 10));
        resultados.setOpaque(false);
        resultados.add(crearResultado("Promedio", promedio));
        resultados.add(crearResultado("Desviación estándar", desviacion));
        resultados.add(crearResultado("Nota mayor", mayor));
        resultados.add(crearResultado("Nota menor", menor));
        mostrarResultadosVacios();
        return Tema.crearTarjeta("Resultados", resultados);
    }

    /** Recuadro con el nombre de un resultado y su valor. */
    private JPanel crearResultado(String titulo, JLabel valor) {
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(Tema.fuente(Font.PLAIN, 13f));
        lblTitulo.setForeground(Tema.TEXTO_SUAVE);
        valor.setFont(Tema.fuente(Font.BOLD, 24f));
        valor.setForeground(Tema.VERDE_OSCURO);
        JPanel recuadro = new JPanel();
        recuadro.setLayout(new BoxLayout(recuadro, BoxLayout.Y_AXIS));
        recuadro.setBackground(Tema.FILA_ALTERNA);
        recuadro.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Tema.BORDE, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        recuadro.add(lblTitulo);
        recuadro.add(valor);
        return recuadro;
    }

    /**
     * Método que gestiona los eventos generados en la ventana principal
     */
    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == calcular) {
            calcularNotas();
        }
        if (evento.getSource() == limpiar) {
            for (JTextField campo : camposNotas) {
                campo.setText("");
                marcarCampo(campo, false);
            }
            mostrarResultadosVacios();
            camposNotas[0].requestFocusInWindow();
        }
    }

    /**
     * Lee las cinco notas, las valida y muestra los resultados. Si falta una
     * nota o un dato no es numérico, genera el mensaje de alerta
     * correspondiente y no hace los cálculos.
     */
    private void calcularNotas() {
        List<String> faltantes = new ArrayList<>();
        List<String> noNumericas = new ArrayList<>();
        List<String> fueraDeRango = new ArrayList<>();
        Notas notas = new Notas();

        for (int i = 0; i < camposNotas.length; i++) {
            String texto = camposNotas[i].getText().trim();
            String nombre = "Nota " + (i + 1);
            marcarCampo(camposNotas[i], false);
            if (texto.isEmpty()) {
                faltantes.add(nombre);
                marcarCampo(camposNotas[i], true);
            } else if (!esNumero(texto)) {
                noNumericas.add(nombre + " («" + texto + "»)");
                marcarCampo(camposNotas[i], true);
            } else {
                double valor = Double.parseDouble(texto.replace(',', '.'));
                if (valor < Notas.NOTA_MINIMA || valor > Notas.NOTA_MAXIMA) {
                    fueraDeRango.add(nombre + " (" + texto + ")");
                    marcarCampo(camposNotas[i], true);
                } else {
                    notas.setNota(i, valor);
                }
            }
        }

        if (!faltantes.isEmpty()) {
            mostrarResultadosVacios();
            JOptionPane.showMessageDialog(this,
                    "Es obligatorio ingresar las cinco notas.\nFalta: " + String.join(", ", faltantes) + ".",
                    "Nota no ingresada", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!noNumericas.isEmpty()) {
            mostrarResultadosVacios();
            JOptionPane.showMessageDialog(this,
                    "Las notas deben ser datos numéricos.\nRevise: " + String.join(", ", noNumericas) + ".",
                    "Dato no numérico", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!fueraDeRango.isEmpty()) {
            mostrarResultadosVacios();
            JOptionPane.showMessageDialog(this,
                    "Las notas deben estar entre 0,0 y 5,0.\nRevise: " + String.join(", ", fueraDeRango) + ".",
                    "Nota fuera de rango", JOptionPane.ERROR_MESSAGE);
            return;
        }

        promedio.setText(FORMATO_DOS.format(notas.calcularPromedio()));
        desviacion.setText(FORMATO_DOS.format(notas.calcularDesviacion()));
        mayor.setText(FORMATO_NOTA.format(notas.calcularMayor()));
        menor.setText(FORMATO_NOTA.format(notas.calcularMenor()));
    }

    /** Acepta números como 4, 3.5 o 3,5 (sin letras ni otros símbolos). */
    private boolean esNumero(String texto) {
        return texto.matches("-?\\d+([.,]\\d+)?");
    }

    /** Pone un borde rojo al campo con error, o le devuelve su borde normal. */
    private void marcarCampo(JTextField campo, boolean conError) {
        if (conError) {
            campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Tema.ROJO, 2, true),
                    BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        } else {
            Tema.estilizarCampo(campo);
        }
    }

    private void mostrarResultadosVacios() {
        for (JLabel etiqueta : new JLabel[] {promedio, desviacion, mayor, menor}) {
            etiqueta.setText("—");
        }
    }
}
