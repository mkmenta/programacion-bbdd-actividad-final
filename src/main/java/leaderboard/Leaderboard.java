package leaderboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Calcula las clasificaciones de jugadores y de equipos.
 */
public final class Leaderboard {

    // No se crean objetos de esta clase: solo tiene métodos static
    private Leaderboard() {
    }

    /**
     * Ordena los jugadores de más a menos puntos.
     *
     * @param players jugadores en cualquier orden
     * @return una lista nueva con los jugadores ordenados
     */
    public static List<Player> rankPlayers(final List<Player> players) {
        // Copiamos la lista para no modificar la original
        List<Player> ranking = new ArrayList<>(players);
        // Compara los jugadores de dos en dos.
        // b va antes que a para ordenar de mayor a menor.
        ranking.sort((a, b) -> Double.compare(a.points(), b.points()));
        return ranking;
    }

    /**
     * Suma los puntos de cada equipo y ordena los equipos de más a menos.
     *
     * @param players jugadores de todos los equipos
     * @return los equipos ordenados
     */
    public static List<Team> rankTeams(final List<Player> players) {
        // Clave: nombre del equipo. Valor: puntos del equipo.
        // LinkedHashMap conserva el orden en el que añadimos los equipos.
        Map<String, Double> pointsByTeam = new LinkedHashMap<>();
        for (Player player : players) {
            // Si el equipo todavía no está en el mapa, empieza con 0 puntos
            double currentPoints = pointsByTeam.getOrDefault(player.team(), 0.0);
            pointsByTeam.put(player.team(), currentPoints + player.points());
        }

        List<Team> ranking = new ArrayList<>();
        for (String name : pointsByTeam.keySet()) {
            ranking.add(new Team(name, pointsByTeam.get(name)));
        }
        ranking.sort((a, b) -> Double.compare(b.points(), a.points()));
        return ranking;
    }
}
