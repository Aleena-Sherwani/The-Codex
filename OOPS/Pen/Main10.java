package Pen;
public class Main10 {
    public static void main(String[] args) {
        // Create pens
        Pen p1 = new Pen("Parker", "Blue", 120.5);
        Pen p2 = new Pen("Dollar", "Black", 25.0);

        // Display pen details
        System.out.println(p1);
        System.out.println(p2);

        // Use pen
        p1.openCap();
        p1.write("Marhaba!");
        p1.closeCap();
        p1.write("Trying again...");

        p2.openCap();
        p2.write("This is my black pen.");
    }
}

