package Points;
class Point3D extends Point2D {
    private double z;

    // Default Constructor
    public Point3D() {
        super(); // Calls Point2D default constructor
        this.z = 0;
    }

    // Parameterized Constructor
    public Point3D(double x, double y, double z) {
        super(x, y); // Calls Point2D constructor
        this.z = z;
    }

    // Copy Constructor
    public Point3D(Point3D p) {
        super(p.getX(), p.getY()); // reuse Point2D constructor
        this.z = p.z;
    }

    // Getter and Setter
    public double getZ() {
        return z;
    }

    public void setZ(double z) {
        this.z = z;
    }

    // Distance between two 3D points
    public double distance(Point3D p) {
        return Math.sqrt(
            Math.pow(getX() - p.getX(), 2) +
            Math.pow(getY() - p.getY(), 2) +
            Math.pow(this.z - p.z, 2)
        );
    }

    @Override
    public String toString() {
        return "(" + getX() + ", " + getY() + ", " + z + ")";
    }
}