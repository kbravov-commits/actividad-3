package notas;

/**
 * Esta clase denominada Notas define un array de cinco notas numéricas de
 * tipo double y los métodos para calcular el promedio, la desviación
 * estándar, la nota mayor y la nota menor.
 */
public class Notas {

    public static final int CANTIDAD_NOTAS = 5;
    public static final double NOTA_MINIMA = 0.0;
    public static final double NOTA_MAXIMA = 5.0;

    private double[] listaNotas; // Array con las notas del estudiante

    /**
     * Constructor de la clase Notas, instancia un array con 5 notas de tipo double
     */
    public Notas() {
        listaNotas = new double[CANTIDAD_NOTAS];
    }

    /**
     * Asigna una nota en una posición del array
     * @param posicion Posición de la nota (de 0 a 4)
     * @param nota Valor de la nota
     */
    public void setNota(int posicion, double nota) {
        listaNotas[posicion] = nota;
    }

    /**
     * Devuelve la nota guardada en una posición del array
     * @param posicion Posición de la nota (de 0 a 4)
     * @return Valor de la nota
     */
    public double getNota(int posicion) {
        return listaNotas[posicion];
    }

    /**
     * Método que calcula el promedio de las notas
     * @return El promedio de las notas
     */
    public double calcularPromedio() {
        double suma = 0;
        for (int i = 0; i < listaNotas.length; i++) { // Se recorre todo el array
            suma = suma + listaNotas[i];
        }
        return suma / listaNotas.length;
    }

    /**
     * Método que calcula la desviación estándar de las notas
     * (desviación poblacional, como en el libro)
     * @return La desviación estándar de las notas
     */
    public double calcularDesviacion() {
        double promedio = calcularPromedio();
        double suma = 0;
        for (int i = 0; i < listaNotas.length; i++) {
            suma += Math.pow(listaNotas[i] - promedio, 2);
        }
        return Math.sqrt(suma / listaNotas.length);
    }

    /**
     * Método que calcula la nota menor del array
     * @return La nota menor
     */
    public double calcularMenor() {
        double menor = listaNotas[0];
        for (int i = 1; i < listaNotas.length; i++) {
            if (listaNotas[i] < menor) {
                menor = listaNotas[i];
            }
        }
        return menor;
    }

    /**
     * Método que calcula la nota mayor del array
     * @return La nota mayor
     */
    public double calcularMayor() {
        double mayor = listaNotas[0];
        for (int i = 1; i < listaNotas.length; i++) {
            if (listaNotas[i] > mayor) {
                mayor = listaNotas[i];
            }
        }
        return mayor;
    }
}
