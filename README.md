# Leaderboard

Programa en Java que lee los puntos de cada jugador y genera una página web con dos clasificaciones:

- **Equipos:** la suma de los puntos de sus jugadores.
- **Jugadores:** los puntos de cada persona.

¡Es la clasificación que usaremos en esta misma actividad!

Para ver la Solución y el código sin resolver:
- Código del reto sin resolver [aquí](https://github.com/mkmenta/programacion-bbdd-actividad-final/tree/sin-resolver).
- Solución: pull request `main` -> rama `sin-resolver` [aquí](https://github.com/mkmenta/programacion-bbdd-actividad-final/pull/2/changes).

## Qué necesitas

- Java 25 (JDK)
- Maven

Para comprobar que los tienes instalados y que Maven usa Java 25:

```bash
mvn -version
```

## Cómo ejecutarlo

Ejecuta estos comandos en la carpeta principal del proyecto (donde está `pom.xml`).

1. Copia `data/players.example.csv` a `data/players.csv` y ve actualizando sus datos (ver más abajo).
2. Compila el código:

   ```bash
   mvn compile
   ```

3. Genera la página web:

   ```bash
   java -cp target/classes leaderboard.Main
   ```

4. Abre `public/index.html` en el navegador.

## Cómo ejecutar los tests

```bash
mvn test
```

## Cómo revisar el estilo del código

```bash
mvn checkstyle:check
```

Usa las reglas de Checkstyle por defecto (Sun Checks). Si algo no las cumple, muestra el archivo, la línea y el
motivo.

## Cómo generar la documentación

```bash
mvn javadoc:javadoc
```

Crea una web a partir de los comentarios `/** ... */` del código. Ábrela en `target/reports/apidocs/index.html`.

## Cómo cambiar los puntos

Edita `data/players.csv`. Los datos iniciales son de ejemplo. Cada línea es un jugador:

```csv
name,team,points
Ana,Equipo Rojo,30
```

- No borres la primera línea.
- No dejes líneas vacías ni espacios alrededor de las comas.
- No uses comas dentro de los nombres.
- Los puntos pueden tener decimales, escritos con punto: `12.5`. En la web se muestran redondeados al número entero
  más cercano.
- Escribe el nombre del equipo exactamente igual en todos sus jugadores.

Después, vuelve a generar la página web (paso 2) y recárgala en el navegador.
