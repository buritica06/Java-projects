# 4. Clases y objetos

Una clase es como un molde, y los objetos son lo que sacas de ese molde. Aquí el molde es un rectángulo.

- `Rectangulo.java` es la clase: guarda los dos lados y sabe calcular su área, su perímetro y su diagonal.
- `ProbadorRectangulo.java` es el programa que la usa: pide los lados, crea el rectángulo y muestra los resultados.

Como son dos archivos, primero se compila y después se ejecuta:

```bash
javac -encoding UTF-8 *.java
java ProbadorRectangulo
```

Con lados 3 y 4 muestra: área 12, perímetro 14 y diagonal 5.

**Fíjate en esto:**

- Los lados son `private`, así que desde afuera solo se cambian con `setLados`.
- Hay dos constructores: uno vacío y otro que recibe las medidas.
- La diagonal sale del teorema de Pitágoras.

## Tu reto

Agrega un método `esCuadrado` que devuelva `true` cuando los dos lados sean iguales.
