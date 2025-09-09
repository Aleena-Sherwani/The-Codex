public class Point {
    // Attributes
    private double x;
    private double y;

    // Default constructor (no values given, initialize to (0,0))
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // Parameterized constructor (when values are given)
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Copy constructor (create a new Point from an existing one)
    public Point(Point other) {
        this.x = other.x;
        this.y = other.y;
    }

    // Getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Setters
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Method to calculate distance from another point
    public double distance(Point other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // Method to display point as text
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
