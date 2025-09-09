package Points;
public class Main11 {
    public static void main(String[] args) {
        // 2D Points
        Point2D p1 = new Point2D(2, 3);
        Point2D p2 = new Point2D(5, 7);
        System.out.println("Point 1 (2D): " + p1);
        System.out.println("Point 2 (2D): " + p2);
        System.out.println("Distance 2D: " + p1.distance(p2));

        // 3D Points
        Point3D p3 = new Point3D(2, 3, 4);
        Point3D p4 = new Point3D(5, 7, 9);
        System.out.println("\nPoint 3 (3D): " + p3);
        System.out.println("Point 4 (3D): " + p4);
        System.out.println("Distance 3D: " + p3.distance(p4));
    }
}