package Characters;
public class Main7 {
    public static void main(String[] args) {
        Character w = new Warrior("Leon", 1);
        Character m = new Mage("Luna", 1);
        Character a = new Archer("Robin", 1);

        System.out.println(w);
        System.out.println(m);
        System.out.println(a);

        // Battle Simulation
        w.attack(m); // warrior attacks mage
        m.attack(w); // mage attacks warrior
        a.attack(m); // archer attacks mage

        System.out.println(w);
        System.out.println(m);
        System.out.println(a);
    }
}
