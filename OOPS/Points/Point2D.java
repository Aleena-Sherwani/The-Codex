package Points;
class Point2D {
    private double x;
    private double y;

    // Default Constructor
    public Point2D() {
        this.x = 0;
        this.y = 0;
    }

    // Parameterized Constructor
    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Copy Constructor
    public Point2D(Point2D p) {
        this.x = p.x;
        this.y = p.y;
    }

    // Getters and Setters
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Distance between two 2D points
    public double distance(Point2D p) {
        return Math.sqrt(Math.pow(this.x - p.x, 2) + Math.pow(this.y - p.y, 2));
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}