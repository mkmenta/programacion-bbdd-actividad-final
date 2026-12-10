package leaderboard;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lee los jugadores de un archivo CSV.
 */
public final class CsvReader {

    // No se crean objetos de esta clase: solo tiene métodos static
    private CsvReader() {
    }

    /**
     * Lee el archivo CSV y crea un jugador por cada línea.
     *
     * @param file ruta del archivo CSV
     * @return los jugadores, en el mismo orden que en el archivo
     * @throws IOException si no se puede leer el archivo
     */
    public static List<Player> readPlayers(final Path file)
            throws IOException {
        List<String> lines = Files.readAllLines(file);
        List<Player> players = new ArrayList<>();

        // Empezamos en 1 para saltarnos la cabecera (name,team,points)
        for (int i = 1; i < lines.size(); i++) {
            String[] columns = lines.get(i).split(",");
            // Los decimales se escriben con punto: 12.5
            double points = Double.parseDouble(columns[2]);
            players.add(new Player(columns[0], columns[1], points));
        }

        return players;
    }
}
