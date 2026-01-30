// World.java
public class World {

    private Player player;
    private Player enemy;
    private int turnCount;

    // Constructor
    public World() {
        turnCount = 0;
    }

    public void setPlayer(Player p) {
        player = p;
    }

    public void setEnemy(Player e) {
        enemy = e;
    }

    // Check if the battle is over
    public boolean isGameOver() {
        return !player.isAlive() || !enemy.isAlive();
    }

    // Get the winner
    public Player getWinner() {
        if (player.isAlive() && !enemy.isAlive()) {
            return player;
        }
        if (!player.isAlive() && enemy.isAlive()) {
            return enemy;
        }
        return null;
    }

    // Display the world state
    public String toString() {
        return "Hero: " + player + "\nEnemy: " + enemy;
    }
}
