// Weapon.java
public class Weapon {

    private String name;
    private int damage;
    private String description;

    // Constructor
    public Weapon(String name, int damage, String description) {
        this.name = name;
        this.damage = damage;
        this.description = description;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

    // toString for displaying weapon info
    public String toString() {
        return name + " (+" + damage + " damage): " + description;
    }
}
