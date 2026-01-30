// Main.java
// Name:Yuki
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create the world
        World world = new World();

        // Create weapons
        Weapon heroWeapon = new Weapon("Silver Sword", 15, "A pretty but strong sword");
        Weapon monsterWeapon = new Weapon("Claws", 8, "Small but sharp claws");

        // Create item
        Item potion = new Item("Health Potion", "Restores some health", 30);

        // Create a hero
        Player hero = new Player("Kim Seon-ho", 100, 10, true);
        hero.equipWeapon(heroWeapon);
        hero.giveItem(potion);

        // Create enemy
        Player monster = new Player("Goblin", 60, 12, false);
        monster.equipWeapon(monsterWeapon);

        // Set world
        world.setPlayer(hero);
        world.setEnemy(monster);

        System.out.println("=== BATTLE START ===");
        System.out.println(world);
        System.out.println();

        // Game loop
        while (!world.isGameOver()) {

            System.out.println("What would you like to do?");
            System.out.println("1. Attack");
            System.out.println("2. Use Item");
            System.out.print("> ");

            int choice = scanner.nextInt();
            System.out.println();

            if (choice == 1) {
                hero.attack(monster);
            } else if (choice == 2) {
                if (hero.getItem() != null) {
                    hero.useItem();
                } else {
                    System.out.println("You don't have any items left.");
                }
            } else {
                System.out.println("You hesitate and lose your turn.");
            }

            if (monster.isAlive()) {
                monster.attack(hero);
            }

            System.out.println();
            System.out.println(world);
            System.out.println();
        }

        System.out.println("=== GAME OVER ===");
        Player winner = world.getWinner();
        if (winner != null) {
            System.out.println(winner.getName() + " wins!");
        }

        scanner.close();
    }
}
