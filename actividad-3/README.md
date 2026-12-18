# Actividad 3 – Programación Orientada a Objetos (2026-2)

Universidad Nacional de Colombia – Sede Medellín
Docente: Walter Hugo Arboleda Mazo
Estudiante: Karen Dayana Bravo Vera

Ejercicios 8.2 y 8.3 del libro *Ejercicios de programación orientada a objetos con Java y UML*
(Leonardo Bermón Angarita), con interfaz gráfica de usuario (Java Swing) e incluyendo la parte propuesta de cada uno.

| Carpeta | Ejercicio | Parte propuesta incluida |
|---|---|---|
| [`ejercicio-8-2-notas`](ejercicio-8-2-notas) | 8.2 Componentes swing (pág. 483) | Alertas cuando un dato no es numérico o falta una nota |
| [`ejercicio-8-3-figuras`](ejercicio-8-3-figuras) | 8.3 Gestión de eventos (pág. 495) | Cubo, prisma e imagen de cada figura |

Cada carpeta es un proyecto independiente con:

- `src/`: código fuente.
- `dist/`: programa listo para ejecutar (`.jar`).
- `docs/capturas/`: imágenes de la interfaz.
- `docs/diagramas/`: diagrama de clases, diagrama de objetos y diagrama de casos de uso (PNG y SVG).
- `README.md`: explicación del ejercicio.

## Cómo ejecutar

Se necesita Java 8 o superior:

```
java -jar ejercicio-8-2-notas/dist/Notas.jar
java -jar ejercicio-8-3-figuras/dist/Figuras.jar
```

En Windows también se puede abrir el `.jar` con doble clic. Para compilar desde el código fuente:

```
cd ejercicio-8-3-figuras
javac -encoding UTF-8 -d bin src/figuras/*.java
java -cp bin figuras.Principal
```
