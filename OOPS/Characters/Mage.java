package Characters;
class Mage extends Character {
    public Mage(String name, int level) {
        super(name, 90, 25, level); // mage has high power but low health
    }

    @Override
    public void attack(Character opponent) {
        System.out.println(this.name + " (Mage) casts a fireball at " + opponent.name + "!");
        opponent.health -= this.power + 10; // magic is powerful
        if (opponent.health < 0) opponent.health = 0;
    }
}