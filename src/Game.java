package MiniGame;

public class Game {
    public static void main(String[] args) {
        // Create hero and monster
        Hero hero1 = new Hero("Arthur", 100, 25, "Sword");
        Monster monster1 = new Monster("Goblin", 60, 15, "Goblin");

        // Dramatic battle simulation
        System.out.println("\u001B[33m--- Battle Start! ---\u001B[0m\n");

        while(hero1.getHealth() > 0 && monster1.getHealth() > 0) {
            hero1.attack(monster1);
            if(monster1.getHealth() <= 0) break; // monster defeated
            monster1.attack(hero1);
        }

        System.out.println("\u001B[33m--- Battle Over! ---\u001B[0m");
        if(hero1.getHealth() > 0)
            System.out.println("\u001B[32mHero Wins!\u001B[0m");
        else
            System.out.println("\u001B[31mMonster Wins!\u001B[0m");

        // Copy constructor demo
        Hero hero2 = new Hero(hero1);
        hero2.setWeapon("Bow");
        System.out.println("\nCopied hero: " + hero2.getName() + " with weapon: " + hero2.getWeapon());

        // Clone demo
        try {
            Hero hero3 = (Hero) hero1.clone();
            hero3.setWeapon("Axe");
            System.out.println("Cloned hero: " + hero3.getName() + " with weapon: " + hero3.getWeapon());
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}