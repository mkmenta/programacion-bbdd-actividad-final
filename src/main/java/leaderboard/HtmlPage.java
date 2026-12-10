package leaderboard;

import java.util.List;

/**
 * Crea la página web con las dos clasificaciones.
 */
public final class HtmlPage {

    // No se crean objetos de esta clase: solo tiene métodos static
    private HtmlPage() {
    }

    /**
     * Crea el HTML completo de la página.
     *
     * @param players jugadores ya ordenados
     * @param teams equipos ya ordenados
     * @return el código HTML
     */
    public static String create(final List<Player> players,
            final List<Team> teams) {
        // Cada %s se sustituye por las filas de una tabla
        return """
                <!DOCTYPE html>
                <html lang="es">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport"
                          content="width=device-width, initial-scale=1">
                    <title>Clasificación</title>
                    <link rel="stylesheet" href="style.css">
                </head>
                <body>
                    <img class="logo"
                         src="assets/img/League_of_Automatas.png"
                         alt="League of Automatas">
                    <h1>Clasificación</h1>

                    <h2>Equipos</h2>
                    <table>
                        <tr><th>Puesto</th><th>Equipo</th><th>Puntos</th></tr>
                        %s
                    </table>

                    <h2>Jugadores</h2>
                    <table>
                        <tr>
                            <th>Puesto</th><th>Jugador</th>
                            <th>Equipo</th><th>Puntos</th>
                        </tr>
                        %s
                    </table>
                </body>
                </html>
                """.formatted(createTeamRows(teams), createPlayerRows(players));
    }

    private static String createTeamRows(final List<Team> teams) {
        StringBuilder rows = new StringBuilder();
        for (int i = 0; i < teams.size(); i++) {
            Team team = teams.get(i);
            // %d se sustituye por un número entero y %s por un texto.
            // Math.round redondea los puntos al entero más cercano.
            rows.append("<tr><td>%d</td><td>%s</td><td>%d</td></tr>"
                    .formatted(i + 1, team.name(), Math.round(team.points())));
        }
        return rows.toString();
    }

    private static String createPlayerRows(final List<Player> players) {
        StringBuilder rows = new StringBuilder();
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            rows.append("<tr><td>%d</td><td>%s</td><td>%s</td><td>%d</td></tr>"
                    .formatted(i + 1, player.name(), player.team(),
                            Math.round(player.points())));
        }
        return rows.toString();
    }
}
