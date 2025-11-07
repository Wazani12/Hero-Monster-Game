package MiniGame;

class Monster extends Character {
    private String monsterType;

    public Monster(String name, int health, int power, String monsterType) {
        super(name, health, power);
        this.monsterType = monsterType;
    }

    public String getMonsterType() { return monsterType; }
    public void setMonsterType(String monsterType) { this.monsterType = monsterType; }

    @Override
    public void attack(Character target) {
        int damage = rand.nextInt(getPower() / 2, getPower() + 1);
        System.out.println("\u001B[35m" + getName() + " (" + monsterType + ") attacks " + target.getName() + " for \u001B[31m" + damage + " damage\u001B[0m!");
        target.setHealth(target.getHealth() - damage);
        System.out.println(target.getName() + " health: \u001B[32m" + target.getHealth() + "\u001B[0m\n");
    }
}