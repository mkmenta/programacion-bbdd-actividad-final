package leaderboard;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaderboardTest {

    // Datos de prueba: no dependen del archivo CSV
    private final Player ana = new Player("Ana", "Rojo", 10.5);
    private final Player luis = new Player("Luis", "Azul", 25);
    private final Player marta = new Player("Marta", "Rojo", 20.25);
    private final List<Player> players = List.of(ana, luis, marta);

    @Test
    void playersAreSortedByPoints() {
        List<Player> expected = List.of(luis, marta, ana);

        assertEquals(expected, Leaderboard.rankPlayers(players));
    }

    @Test
    void teamPointsAreAddedAndSorted() {
        // Rojo: 10.5 + 20.25 = 30.75 puntos. Azul: 25 puntos.
        List<Team> expected = List.of(new Team("Rojo", 30.75), new Team("Azul", 25));

        assertEquals(expected, Leaderboard.rankTeams(players));
    }
}
