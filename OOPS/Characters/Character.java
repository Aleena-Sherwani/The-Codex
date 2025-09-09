package Characters;
class Character {
    protected String name;
    protected int health;
    protected int power;
    protected int level;

    public Character(String name, int health, int power, int level) {
        this.name = name;
        this.health = health;
        this.power = power;
        this.level = level;
    }

    public void attack(Character opponent) {
        System.out.println(this.name + " attacks " + opponent.name + " with power " + power);
        opponent.health -= this.power;
        if (opponent.health < 0) opponent.health = 0;
    }

    public void heal() {
        this.health += 20;
        System.out.println(this.name + " healed! New health: " + this.health);
    }

    public void levelUp() {
        this.level++;
        this.power += 5;
        this.health += 10;
        System.out.println(this.name + " leveled up to " + this.level);
    }

    @Override
    public String toString() {
        return name + " [Health=" + health + ", Power=" + power + ", Level=" + level + "]";
    }
}