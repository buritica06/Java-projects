# 2. Condicionales

Aquí el programa empieza a decidir: si pasa una cosa hace esto, y si no, hace lo otro.

## NotaDefinitiva

Pide tres notas de 0 a 5. Las dos primeras valen el 30 % cada una y la tercera, el 40 %.

```bash
java NotaDefinitiva.java
```

| Nota definitiva | Mensaje |
| --- | --- |
| Menos de 3 | Deficiente |
| Desde 3 y menos de 3,9 | Aceptable, debes mejorar |
| 3,9 o más | Excelente, sigue así |

Con 3,5, 4 y 4,2 la definitiva es 3,93.

**Fíjate en esto:** en el `else if` no hace falta volver a preguntar si la nota es mayor o igual a 3. Si fuera menor, ya habría entrado en el primer `if`.

## SalarioSemanal

A un obrero le pagan $15.000 por cada una de las primeras 40 horas y $20.000 por cada hora extra. ¿Cuánto gana en la semana?

```bash
java SalarioSemanal.java
```

Con 48 horas: 40 × 15.000 + 8 × 20.000 = $760.000.

**Fíjate en esto:** los valores están arriba, con nombre propio. Si cambia la tarifa, solo se toca una línea.

## Tu reto

Haz que en `SalarioSemanal` las horas que pasen de 48 se paguen a $25.000.
