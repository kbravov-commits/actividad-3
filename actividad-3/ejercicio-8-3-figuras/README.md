# Ejercicio 8.3 – Gestión de eventos: Figuras geométricas

Libro: *Ejercicios de programación orientada a objetos con Java y UML*, página 495.

**Enunciado:** programa con interfaz gráfica que calcula el volumen y la superficie del cilindro (radio y altura),
la esfera (radio) y la pirámide (base, altura y apotema), con una jerarquía de clases para las figuras.

**Parte propuesta:**

- Agregar el cubo y el prisma.
- Agregar a cada figura su imagen.

## Qué hace el programa

La ventana principal tiene un botón con la imagen de cada figura. Cada botón abre la ventana de su figura, donde se
escriben las medidas en centímetros y se calcula el volumen (cm³) y la superficie (cm²).

| Figura | Medidas | Volumen | Superficie |
|---|---|---|---|
| Cilindro | radio r, altura h | π · r² · h | 2π · r · h + 2π · r² |
| Esfera | radio r | 4/3 · π · r³ | 4π · r² |
| Pirámide (base cuadrada) | base b, altura h, apotema a | b² · h / 3 | b² + 2 · b · a |
| Cubo | lado l | l³ | 6 · l² |
| Prisma rectangular | largo l, ancho a, altura h | l · a · h | 2 · (l·a + l·h + a·h) |

Las imágenes se dibujan con Java2D en la clase `IconoFigura` (no son archivos), y en la ventana de cada figura
muestran las letras de sus medidas.

Mensajes de error (`JOptionPane`):

- Campo nulo: falta una medida.
- Error en formato de número: el dato no es numérico.
- La medida debe ser mayor que cero.
- En la pirámide, el apotema debe ser mayor que la altura y que la mitad de la base (si no, la pirámide no existe).

## Clases

- `FiguraGeometrica` (abstracta): volumen y superficie, con los métodos abstractos `calcularVolumen` y
  `calcularSuperficie`. Sus subclases son `Cilindro`, `Esfera`, `Piramide`, `Cubo` y `Prisma`.
- `VentanaFigura` (abstracta, hereda de `JDialog`): ventana común para pedir medidas y mostrar resultados. Sus
  subclases `VentanaCilindro`, `VentanaEsfera`, `VentanaPiramide`, `VentanaCubo` y `VentanaPrisma` indican qué
  medidas se piden y qué figura se crea.
- `VentanaPrincipal`: botones de las cinco figuras.
- `IconoFigura` y `TipoFigura`: imagen y nombre de cada figura.

## Diferencias con el libro

- El volumen de la esfera del libro usa 1.333 en lugar de 4/3. Aquí se usa 4.0 / 3.0 (con radio 1,5 da 14,14 cm³).
- Las tres ventanas del libro repetían el mismo código; aquí comparten la clase abstracta `VentanaFigura`.
- Cada ventana se crea una sola vez y se vuelve a mostrar al pulsar su botón.

## Ejecución

```
java -jar dist/Figuras.jar
```
