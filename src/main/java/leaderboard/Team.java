package leaderboard;

/**
 * Datos de un equipo. Sus puntos son la suma de los de sus jugadores.
 *
 * @param name nombre del equipo
 * @param points puntos del equipo
 */
public record Team(String name, double points) {
}
