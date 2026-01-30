// Item.java
public class Item {

    private String name;
    private String description;
    private int healAmount;

    // Constructor
    public Item(String name, String description, int healAmount) {
        this.name = name;
        this.description = description;
        this.healAmount = healAmount;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getHealAmount() {
        return healAmount;
    }

    // toString for displaying item info
    public String toString() {
        return name + ": " + description + " (+" + healAmount + " HP)";
    }
}
