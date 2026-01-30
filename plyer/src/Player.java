// Player.java
public class Player {

    private String name;
    private int maxHp;
    private int currentHp;
    private int baseAttack;
    private boolean isMainCharacter;
    private Weapon weapon;
    private Item item;

    // Constructor
    public Player(String name, int maxHp, int baseAttack, boolean isMainCharacter) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.baseAttack = baseAttack;
        this.isMainCharacter = isMainCharacter;
        this.weapon = null;
        this.item = null;
    }

    // Attack another player
    public void attack(Player target) {
        int damage = baseAttack;

        if (weapon != null) {
            damage = damage + weapon.getDamage();
        }

        System.out.println(name + " attacks " + target.getName() +
                " and deals " + damage + " damage.");

        target.takeDamage(damage);
    }

    // Take damage
    public void takeDamage(int damage) {
        currentHp = currentHp - damage;

        if (currentHp < 0) {
            currentHp = 0;
        }

        if (currentHp > 0) {
            System.out.println(name + " HP: " + currentHp + "/" + maxHp);
        } else {
            System.out.println(name + " has been defeated.");
        }
    }

    // Use item to heal
    public void useItem() {
        if (item != null) {
            currentHp = currentHp + item.getHealAmount();

            if (currentHp > maxHp) {
                currentHp = maxHp;
            }

            System.out.println(name + " uses " + item.getName() +
                    " and feels better.");
            System.out.println(name + " HP: " + currentHp + "/" + maxHp);

            item = null;
        }
    }

    // Equip a weapon
    public void equipWeapon(Weapon w) {
        weapon = w;
    }

    // Give an item
    public void giveItem(Item i) {
        item = i;
    }

    // Check if alive
    public boolean isAlive() {
        return currentHp > 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public Item getItem() {
        return item;
    }

    // Display player status
    public String toString() {
        String role;

        if (isMainCharacter) {
            role = "HERO";
        } else {
            role = "NPC";
        }

        String weaponName;
        if (weapon != null) {
            weaponName = weapon.getName();
        } else {
            weaponName = "none";
        }

        String itemName;
        if (item != null) {
            itemName = item.getName();
        } else {
            itemName = "none";
        }

        return name + " [" + role + "] HP: " + currentHp + "/" + maxHp +
                " | Weapon: " + weaponName +
                " | Item: " + itemName;
    }
}
