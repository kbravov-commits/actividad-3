# Ejercicio 8.2 – Componentes swing: Notas

Libro: *Ejercicios de programación orientada a objetos con Java y UML*, página 483.

**Enunciado:** programa con interfaz gráfica que pide cinco notas de un estudiante y muestra en la parte inferior de
la ventana el promedio, la desviación estándar, la nota mayor y la nota menor.

**Parte propuesta:**

- Mensaje de alerta cuando se ingresan datos que no son numéricos.
- Es obligatorio ingresar las cinco notas: mensaje de alerta cuando falta alguna.

## Qué hace el programa

- Cinco campos de texto (`JTextField`) para las notas. Se acepta coma o punto decimal (3,5 o 3.5).
- **Calcular:** valida las notas y muestra los cuatro resultados. Los campos con error se marcan en rojo.
- **Limpiar:** borra las notas y los resultados.

Alertas (`JOptionPane`):

| Caso | Mensaje |
|---|---|
| Falta una o varias notas | «Es obligatorio ingresar las cinco notas», con las notas que faltan |
| Un dato no es numérico | «Las notas deben ser datos numéricos», con los datos que fallan |
| Una nota no está entre 0,0 y 5,0 | «Las notas deben estar entre 0,0 y 5,0» |

La desviación estándar es la poblacional, como en el libro: raíz de la suma de (nota − promedio)² dividida entre 5.

## Diferencias con el libro

- El método `calcularPromedio` del libro recorre el arreglo desde la posición 1 y deja por fuera la primera nota.
  Por eso, con las notas 5; 4,5; 4; 3,5 y 3 el libro muestra un promedio de 3,00. Aquí se recorre desde la posición 0
  y el promedio correcto es 4,00, con una desviación de 0,71.
- El arreglo `listaNotas` es privado y se usa con `setNota` y `getNota`.
- Se agregó la validación del rango de 0,0 a 5,0, la escala de notas de la universidad.

## Ejecución

```
java -jar dist/Notas.jar
```
