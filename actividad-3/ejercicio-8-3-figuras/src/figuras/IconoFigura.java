package figuras;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;

import javax.swing.Icon;

/**
 * Imagen de una figura geométrica, dibujada con Java2D. Se usa en los
 * botones de la ventana principal y en la ventana de cada figura.
 * Con tamaños grandes también muestra las letras de cada medida.
 */
public class IconoFigura implements Icon {

    private static final Color BORDE = new Color(0x1B5E20);
    private static final Color CARA_CLARA = new Color(0xE8F5E9);
    private static final Color CARA_MEDIA = new Color(0xC8E6C9);
    private static final Color CARA_OSCURA = new Color(0x81C784);
    private static final Color COTA = new Color(0xC62828);

    private final TipoFigura tipo;
    private final int tamano;

    /**
     * Constructor de la clase IconoFigura
     * @param tipo Figura que se dibuja
     * @param tamano Ancho y alto de la imagen, en píxeles
     */
    public IconoFigura(TipoFigura tipo, int tamano) {
        this.tipo = tipo;
        this.tamano = tamano;
    }

    @Override
    public int getIconWidth() {
        return tamano;
    }

    @Override
    public int getIconHeight() {
        return tamano;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g2.translate(x, y);
        switch (tipo) {
            case CILINDRO:
                dibujarCilindro(g2);
                break;
            case ESFERA:
                dibujarEsfera(g2);
                break;
            case PIRAMIDE:
                dibujarPiramide(g2);
                break;
            case CUBO:
                dibujarCaja(g2, 0.47, 0.47, 0.20, 0.18, "l", null, null);
                break;
            default:
                dibujarCaja(g2, 0.56, 0.36, 0.26, 0.20, "l", "a", "h");
                break;
        }
        g2.dispose();
    }

    // ---- Figuras ----------------------------------------------------------

    private void dibujarCilindro(Graphics2D g) {
        double cx = 0.5, rx = 0.30, ry = 0.09, arriba = 0.20, abajo = 0.80;
        Path2D cuerpo = new Path2D.Double();
        cuerpo.moveTo(p(cx - rx), p(arriba));
        cuerpo.lineTo(p(cx - rx), p(abajo));
        cuerpo.append(new Arc2D.Double(p(cx - rx), p(abajo - ry), p(2 * rx), p(2 * ry), 180, 180, Arc2D.OPEN), true);
        cuerpo.lineTo(p(cx + rx), p(arriba));
        cuerpo.closePath();
        g.setPaint(new GradientPaint((float) p(cx - rx), 0, CARA_OSCURA, (float) p(cx + rx * 0.2), 0, CARA_CLARA));
        g.fill(cuerpo);
        g.setPaint(BORDE);
        g.setStroke(linea(1.0));
        g.draw(new Line2D.Double(p(cx - rx), p(arriba), p(cx - rx), p(abajo)));
        g.draw(new Line2D.Double(p(cx + rx), p(arriba), p(cx + rx), p(abajo)));
        g.draw(new Arc2D.Double(p(cx - rx), p(abajo - ry), p(2 * rx), p(2 * ry), 180, 180, Arc2D.OPEN));
        oculta(g, new Arc2D.Double(p(cx - rx), p(abajo - ry), p(2 * rx), p(2 * ry), 0, 180, Arc2D.OPEN));
        Shape tapa = new Ellipse2D.Double(p(cx - rx), p(arriba - ry), p(2 * rx), p(2 * ry));
        g.setPaint(CARA_MEDIA);
        g.fill(tapa);
        g.setPaint(BORDE);
        g.setStroke(linea(1.0));
        g.draw(tapa);
        if (conCotas()) {
            cota(g, cx, arriba, cx + rx, arriba, "r", 0.0, 0.055);
            cota(g, cx + rx + 0.07, arriba, cx + rx + 0.07, abajo, "h", 0.045, 0.0);
        }
    }

    private void dibujarEsfera(Graphics2D g) {
        double cx = 0.5, cy = 0.5, r = 0.34;
        Shape esfera = new Ellipse2D.Double(p(cx - r), p(cy - r), p(2 * r), p(2 * r));
        g.setPaint(new RadialGradientPaint(new Point2D.Double(p(cx - r * 0.35), p(cy - r * 0.4)),
                (float) p(r * 1.4), new float[] {0f, 1f}, new Color[] {CARA_CLARA, CARA_OSCURA}));
        g.fill(esfera);
        double ry = 0.10;
        g.setPaint(BORDE);
        g.setStroke(linea(1.0));
        g.draw(new Arc2D.Double(p(cx - r), p(cy - ry), p(2 * r), p(2 * ry), 180, 180, Arc2D.OPEN));
        oculta(g, new Arc2D.Double(p(cx - r), p(cy - ry), p(2 * r), p(2 * ry), 0, 180, Arc2D.OPEN));
        g.setPaint(BORDE);
        g.setStroke(linea(1.2));
        g.draw(esfera);
        if (conCotas()) {
            g.fill(new Ellipse2D.Double(p(cx) - 2.5, p(cy) - 2.5, 5, 5));
            cota(g, cx, cy, cx + r, cy, "r", 0.0, -0.07);
        }
    }

    private void dibujarPiramide(Graphics2D g) {
        double[] fi = {0.12, 0.80}, fd = {0.64, 0.80}, ad = {0.88, 0.64}, ai = {0.36, 0.64};
        double[] cima = {0.50, 0.12};
        Path2D frente = poligono(fi, fd, cima);
        Path2D lado = poligono(fd, ad, cima);
        g.setPaint(new GradientPaint((float) p(0.2), (float) p(0.2), CARA_CLARA, (float) p(0.4), (float) p(0.8), CARA_MEDIA));
        g.fill(frente);
        g.setPaint(CARA_OSCURA);
        g.fill(lado);
        oculta(g, linea(ai, fi));
        oculta(g, linea(ai, ad));
        oculta(g, linea(ai, cima));
        g.setPaint(BORDE);
        g.setStroke(linea(1.0));
        g.draw(frente);
        g.draw(lado);
        if (conCotas()) {
            double[] centro = {(fi[0] + ad[0]) / 2, (fi[1] + ad[1]) / 2};
            double[] medioLado = {(fd[0] + ad[0]) / 2, (fd[1] + ad[1]) / 2};
            oculta(g, linea(cima, centro));
            etiqueta(g, "h", centro[0] - 0.065, (cima[1] + centro[1]) / 2 + 0.04);
            g.setPaint(COTA);
            g.setStroke(linea(1.0));
            g.draw(linea(cima, medioLado));
            etiqueta(g, "a", (cima[0] + medioLado[0]) / 2 + 0.075, (cima[1] + medioLado[1]) / 2);
            etiqueta(g, "b", (fi[0] + fd[0]) / 2, fi[1] + 0.10);
        }
    }

    /**
     * Dibuja un cubo o un prisma rectangular: una cara frontal y su
     * desplazamiento hacia atrás.
     */
    private void dibujarCaja(Graphics2D g, double ancho, double alto, double dx, double dy,
                             String largo, String fondo, String altura) {
        double x0 = 0.5 - (ancho + dx) / 2, y0 = 0.5 - (alto - dy) / 2 + 0.03;
        double[] fsi = {x0, y0}, fsd = {x0 + ancho, y0};
        double[] fii = {x0, y0 + alto}, fid = {x0 + ancho, y0 + alto};
        double[] asi = {x0 + dx, y0 - dy}, asd = {x0 + ancho + dx, y0 - dy};
        double[] aid = {x0 + ancho + dx, y0 + alto - dy}, aii = {x0 + dx, y0 + alto - dy};
        g.setPaint(CARA_MEDIA);
        g.fill(poligono(fsi, fsd, fid, fii));
        g.setPaint(CARA_CLARA);
        g.fill(poligono(fsi, asi, asd, fsd));
        g.setPaint(CARA_OSCURA);
        g.fill(poligono(fsd, asd, aid, fid));
        oculta(g, linea(aii, asi));
        oculta(g, linea(aii, aid));
        oculta(g, linea(aii, fii));
        g.setPaint(BORDE);
        g.setStroke(linea(1.0));
        g.draw(poligono(fsi, fsd, fid, fii));
        g.draw(poligono(fsi, asi, asd, fsd));
        g.draw(poligono(fsd, asd, aid, fid));
        if (conCotas()) {
            etiqueta(g, largo, (fii[0] + fid[0]) / 2, fii[1] + 0.09);
            if (fondo != null) {
                etiqueta(g, fondo, (fid[0] + aid[0]) / 2 + 0.05, (fid[1] + aid[1]) / 2 + 0.06);
            }
            if (altura != null) {
                etiqueta(g, altura, fsi[0] - 0.06, (fsi[1] + fii[1]) / 2 + 0.03);
            }
        }
    }

    // ---- Ayudas de dibujo ------------------------------------------------

    private boolean conCotas() {
        return tamano >= 110;
    }

    /** Convierte una coordenada de 0 a 1 en píxeles. */
    private double p(double v) {
        return v * tamano;
    }

    private Stroke linea(double grosor) {
        return new BasicStroke((float) Math.max(1.0, grosor * tamano / 70.0),
                BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
    }

    private Line2D linea(double[] a, double[] b) {
        return new Line2D.Double(p(a[0]), p(a[1]), p(b[0]), p(b[1]));
    }

    private Path2D poligono(double[]... puntos) {
        Path2D forma = new Path2D.Double();
        forma.moveTo(p(puntos[0][0]), p(puntos[0][1]));
        for (int i = 1; i < puntos.length; i++) {
            forma.lineTo(p(puntos[i][0]), p(puntos[i][1]));
        }
        forma.closePath();
        return forma;
    }

    /** Dibuja una arista oculta con línea punteada. */
    private void oculta(Graphics2D g, Shape forma) {
        float paso = (float) Math.max(2.0, tamano / 30.0);
        g.setPaint(new Color(0x1B5E20, false).brighter());
        g.setStroke(new BasicStroke((float) Math.max(1.0, tamano / 110.0), BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_ROUND, 1f, new float[] {paso, paso}, 0f));
        g.draw(forma);
    }

    /** Línea de medida roja con su letra. */
    private void cota(Graphics2D g, double x1, double y1, double x2, double y2, String letra,
                      double dx, double dy) {
        g.setPaint(COTA);
        g.setStroke(linea(1.0));
        g.draw(new Line2D.Double(p(x1), p(y1), p(x2), p(y2)));
        etiqueta(g, letra, (x1 + x2) / 2 + dx, (y1 + y2) / 2 + dy);
    }

    private void etiqueta(Graphics2D g, String letra, double x, double y) {
        g.setPaint(COTA);
        g.setFont(new Font(Font.SERIF, Font.BOLD | Font.ITALIC, (int) Math.round(tamano * 0.11)));
        int ancho = g.getFontMetrics().stringWidth(letra);
        g.drawString(letra, (float) (p(x) - ancho / 2.0), (float) (p(y) + tamano * 0.035));
    }
}
