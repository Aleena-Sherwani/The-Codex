public class Point1 {
    private double x;
    private double y;

    // Constructor
    public Point1(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Copy Constructor
    public Point1(Point1 other) {
        this.x = other.x;
        this.y = other.y;
    }

    // Getters
    public double getX() { return x; }
    public double getY() { return y; }

    // Setters
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

    // Distance between two points
    public double distance(Point1 other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // toString
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

