package leaderboard;

/**
 * Datos de un jugador.
 *
 * Un record es una clase sencilla que solo guarda datos. Java crea
 * automáticamente el constructor y los métodos name(), team() y points().
 *
 * @param name nombre del jugador
 * @param team nombre de su equipo
 * @param points puntos del jugador (pueden tener decimales)
 */
public record Player(String name, String team, double points) {
}
