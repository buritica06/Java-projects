# 1. Operaciones básicas

El punto de partida: pedir datos, hacer una cuenta y mostrar el resultado.

## OperacionesBasicas

Pide dos números y muestra la suma, la resta, la multiplicación y la división.

```bash
java OperacionesBasicas.java
```

Con 7 y 2,5 muestra: suma 9.5, resta 4.5, multiplicación 17.5 y división 2.8.

**Fíjate en esto:** antes de dividir se revisa que el segundo número no sea cero.

## PorcentajeReunion

En una reunión familiar hay hombres, mujeres y niños. El programa pregunta cuántos hay de cada uno y dice qué porcentaje representan.

```bash
java PorcentajeReunion.java
```

Con 3 hombres, 5 mujeres y 2 niños, el resultado es 30 %, 50 % y 20 %.

**Fíjate en esto:** el total se guarda como `double`. Si fuera `int`, Java haría la división sin decimales y `3 / 10` daría 0.

## Tu reto

Agrega a `OperacionesBasicas` el residuo de la división. Pista: se usa el símbolo `%`.
