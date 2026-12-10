package leaderboard;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Programa principal: genera la página web de la clasificación.
 */
public final class Main {

    // No se crean objetos de esta clase: solo tiene el método main
    private Main() {
    }

    /**
     * Lee los jugadores, calcula las clasificaciones y escribe la web.
     *
     * @param args no se usan
     * @throws IOException si no se puede leer el CSV o escribir la web
     */
    public static void main(final String[] args) throws IOException {
        // 1. Leer los datos
        Path csv = Path.of("data/players.csv");
        List<Player> players = CsvReader.readPlayers(csv);

        // 2. Calcular las clasificaciones
        List<Player> playerRanking = Leaderboard.rankPlayers(players);
        List<Team> teamRanking = Leaderboard.rankTeams(players);

        // 3. Generar la página web
        String html = HtmlPage.create(playerRanking, teamRanking);
        Files.writeString(Path.of("public/index.html"), html);
        System.out.println("Web generada en public/index.html");
    }
}
