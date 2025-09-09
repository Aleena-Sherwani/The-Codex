package Characters;
class Warrior extends Character {
    public Warrior(String name, int level) {
        super(name, 150, 20, level); // warrior has more health
    }

    @Override
    public void attack(Character opponent) {
        System.out.println(this.name + " (Warrior) slashes " + opponent.name + " with sword!");
        opponent.health -= this.power + 5; // stronger attack
        if (opponent.health < 0) opponent.health = 0;
    }
}
