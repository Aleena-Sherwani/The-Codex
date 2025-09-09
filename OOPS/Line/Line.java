public class Line extends Point {
    private Point endPoint;

    // Constructor (startPoint comes from Point, endPoint is separate)
    public Line(Point startPoint, Point endPoint) {
        super(startPoint); // parent = startPoint
        this.endPoint = new Point(endPoint); // copy to avoid aliasing
    }

    // Copy Constructor
    public Line(Line other) {
        super(other.getX(), other.getY()); // parent has startPoint
        this.endPoint = new Point(other.endPoint);
    }

    // Getter for endPoint
    public Point getEndPoint() {
        return new Point(endPoint);
    }

    // Setter for endPoint
    public void setEndPoint(Point endPoint) {
        this.endPoint = new Point(endPoint);
    }

    // Getter for startPoint (from parent Point)
    public Point getStartPoint() {
        return new Point(getX(), getY());
    }

    // Setter for startPoint
    public void setStartPoint(Point startPoint) {
        setX(startPoint.getX());
        setY(startPoint.getY());
    }

    // Length of the line
    public double length() {
        return this.distance(endPoint); // distance() inherited from Point
    }

    // toString
    @Override
    public String toString() {
        return "Line from " + getStartPoint() + " to " + endPoint + " | Length = " + length();
    }
}
