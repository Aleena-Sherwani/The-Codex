package Shapes;
class Triangle1 extends Shape {
    private double a, b, c; // sides

    public Triangle1(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double s = (a + b + c) / 2; // semi-perimeter
        return Math.sqrt(s * (s - a) * (s - b) * (s - c)); // Heron's formula
    }

    @Override
    public double perimeter() {
        return a + b + c;
    }

    @Override
    public String toString() {
        return "Triangle [sides=" + a + ", " + b + ", " + c +
               ", area=" + area() + ", perimeter=" + perimeter() + "]";
    }
}