package Characters;
class Archer extends Character {
    public Archer(String name, int level) {
        super(name, 110, 18, level); // balanced stats
    }

    @Override
    public void attack(Character opponent) {
        System.out.println(this.name + " (Archer) shoots an arrow at " + opponent.name + "!");
        opponent.health -= this.power; // normal damage
        if (opponent.health < 0) opponent.health = 0;
    }
}
