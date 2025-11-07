package MiniGame;

class Hero extends Character implements Cloneable {
    private String weapon;

    public Hero(String name, int health, int power, String weapon) {
        super(name, health, power);
        this.weapon = weapon;
    }

    public Hero(Hero h) { // copy constructor
        super(h.getName(), h.getHealth(), h.getPower());
        this.weapon = h.weapon;
    }

    public String getWeapon() { return weapon; }
    public void setWeapon(String weapon) { this.weapon = weapon; }

    @Override
    public void attack(Character target) {
        int damage = rand.nextInt(getPower() / 2, getPower() + 1); // random damage between half power and full power
        System.out.println("\u001B[34m" + getName() + " attacks " + target.getName() + " with " + weapon + " for \u001B[31m" + damage + " damage\u001B[0m!");
        target.setHealth(target.getHealth() - damage);
        System.out.println(target.getName() + " health: \u001B[32m" + target.getHealth() + "\u001B[0m\n");
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}