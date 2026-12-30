# 5. Calculadora

Una calculadora con ventana, hecha con Swing y el diseñador visual de NetBeans.

![Ventana de la calculadora](calculadora.png)

## Cómo abrirla

Desde la terminal, dentro de esta carpeta:

```bash
java src/Calculadora.java
```

En NetBeans: **File → Open Project**, elige la carpeta `05-calculadora` y presiona **Run**. El proyecto aparece con el nombre `Interfaz_Grafica`.

## Qué hace cada botón

| Botón | Para qué sirve |
| --- | --- |
| `+` `-` `*` `/` | Suma, resta, multiplica y divide |
| `%` | Porcentaje: `20 % 50 =` da 10, el 20 por ciento de 50 |
| `x^2` `x^3` | Eleva al cuadrado o al cubo |
| `sqrt` | Raíz cuadrada |
| `1/x` | Divide 1 entre el número |
| `+/-` | Cambia el signo |
| `bin` | Pasa el número a binario: 5 se convierte en 101 |
| `dec` | Pasa de binario a decimal: 101 se convierte en 5 |
| `<-` | Borra el último dígito |
| `c` | Borra todo y empieza de nuevo |

También funciona con el teclado: los números, las cuatro operaciones, `%`, Enter para el resultado y la tecla de borrar.

## Cómo está organizado

- `src/Calculadora.java`: el programa.
- `src/Calculadora.form`: el diseño de la ventana. NetBeans lo usa para mostrar el editor visual.
- `nbproject`, `build.xml` y `manifest.mf`: la configuración del proyecto. No hace falta tocarlos.

En `Calculadora.java`, la parte entre `GEN-BEGIN` y `GEN-END` la escribe NetBeans. Si quieres mover o agregar botones, hazlo desde el editor visual, porque lo que cambies ahí a mano se pierde. La lógica está después: lo que hace cada botón, luego la pantalla y al final las operaciones.

## Tu reto

Agrega un botón que calcule el seno del número que está en la pantalla. Pista: `Math.sin` trabaja en radianes, así que primero usa `Math.toRadians`.
