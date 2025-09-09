public class Main2 {
    public static void main(String[] args) {
        Point start = new Point(0, 0);
        Point end = new Point(3, 4);

        Line line1 = new Line(start, end);
        Line line2 = new Line(line1); // copy constructor

        System.out.println(line1);
        System.out.println(line2);

        // Test setters
        line1.setStartPoint(new Point(1, 2));
        line1.setEndPoint(new Point(5, 6));

        System.out.println("After changing points: " + line1);
    }
}


