public class Main1 {
    public static void main(String[] args) {
        Point p1 = new Point(); // default (0,0)
        Point p2 = new Point(3, 4); // parameterized
        Point p3 = new Point(p2); // copy constructor

        System.out.println("p1: " + p1); 
        System.out.println("p2: " + p2); 
        System.out.println("p3: " + p3); 
        System.out.println("Distance between p1 and p2: " + p1.distance(p2));
    }
}
