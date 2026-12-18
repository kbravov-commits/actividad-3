package figuras;

/**
 * Tipos de figura geométrica que maneja el programa.
 */
public enum TipoFigura {
    CILINDRO("Cilindro"),
    ESFERA("Esfera"),
    PIRAMIDE("Pirámide"),
    CUBO("Cubo"),
    PRISMA("Prisma");

    private final String nombre;

    TipoFigura(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
