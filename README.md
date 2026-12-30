# Ejercicios de Java

Aquí guardo mis ejercicios de estudiante para aprender a programar en Java. Van de lo más básico, como sumar dos números, hasta una calculadora con ventana y botones.

Si estás empezando, puedes copiarlos, ejecutarlos, dañarlos y volverlos a armar.

![Calculadora hecha en Java](05-calculadora/calculadora.png)

## Qué vas a encontrar

Las carpetas están numeradas de lo más fácil a lo más difícil. Cada una explica sus ejercicios y te deja un reto para practicar.

| Carpeta | Ejercicios | Qué se practica |
| --- | --- | --- |
| [01-operaciones-basicas](01-operaciones-basicas) | Cuatro operaciones y porcentajes de una reunión | Variables y cálculos |
| [02-condicionales](02-condicionales) | Nota definitiva y salario semanal | `if`, `else if` y `else` |
| [03-arreglos](03-arreglos) | Promedio, mayor, pares e impares de un vector | Arreglos, ciclos `for` y métodos |
| [04-clases-y-objetos](04-clases-y-objetos) | Área, perímetro y diagonal de un rectángulo | Clases, constructores y métodos |
| [05-calculadora](05-calculadora) | Calculadora con ventana | Interfaz gráfica con Swing |

## Cómo ejecutarlos en tu computador

### 1. Instala Java

Necesitas el JDK, que es el Java para programar. Sirve desde la versión 11, pero te recomiendo la 21, que puedes bajar gratis de [Adoptium](https://adoptium.net).

Para saber si ya lo tienes, abre una terminal y escribe:

```bash
java -version
```

Si aparece un número de versión, sigue al paso 2.

### 2. Copia el repositorio

Con Git:

```bash
git clone https://github.com/buritica06/Java-projects.git
cd Java-projects
```

Sin Git: en la página del repositorio, presiona el botón verde **Code**, luego **Download ZIP**, y descomprime el archivo. Después abre la terminal dentro de esa carpeta.

### 3. Ejecuta un ejercicio

```bash
java 01-operaciones-basicas/OperacionesBasicas.java
```

Se abre una ventana que te pide los datos. Si no la ves, revisa detrás de las otras ventanas. Para salir en cualquier momento, presiona **Cancelar**.

Con los demás es igual, solo cambia la ruta:

```bash
java 01-operaciones-basicas/PorcentajeReunion.java
java 02-condicionales/NotaDefinitiva.java
java 02-condicionales/SalarioSemanal.java
java 03-arreglos/Vectores.java
java 05-calculadora/src/Calculadora.java
```

El del rectángulo usa dos archivos, así que primero se compila y después se ejecuta:

```bash
cd 04-clases-y-objetos
javac -encoding UTF-8 *.java
java ProbadorRectangulo
```

## Si algo no funciona

| Lo que ves | Qué hacer |
| --- | --- |
| `java` no se reconoce como comando | Falta instalar el JDK. Si ya lo instalaste, cierra la terminal y ábrela de nuevo. |
| `Could not find or load main class` con un archivo `.java` | Tu versión de Java es anterior a la 11 o la ruta está mal escrita. Revisa que la terminal esté en la carpeta `Java-projects`. |
| Las tildes o la ñ salen con símbolos raros | Pasa en Windows con versiones anteriores a Java 18. Agrega esta opción: `java -Dfile.encoding=UTF-8 archivo.java` |
| `HeadlessException` | Estás en un equipo sin pantalla, como un servidor. Estos programas abren ventanas, así que ejecútalos en tu computador. |

## Si quieres usar o mejorar el código

Puedes copiarlo, cambiarlo y compartirlo gratis. Solo conserva el aviso con mi nombre que está en la [licencia MIT](LICENSE). Si encuentras un error o tienes una duda, cuéntamelo en la pestaña [Issues](https://github.com/buritica06/Java-projects/issues).

Si es para una tarea, intenta resolverla primero por tu cuenta y usa esto para comparar. Así se aprende mucho más.

## Autor

Ricardo Buriticá, [@buritica06](https://github.com/buritica06)
