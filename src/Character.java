package MiniGame;
import java.util.Random;
import java.util.ArrayList;

abstract class Character {
    private String name;
    private int health;
    protected int power;
    protected Random rand = new Random();

    public Character(String name, int health, int power) {
        this.name = name;
        this.health = health;
        this.power = power;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = Math.max(health, 0); } // health cannot be negative
    public int getPower() { return power; }

    public abstract void attack(Character target);
}
