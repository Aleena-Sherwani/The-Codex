package Shapes;
// Abstract Shape class
abstract class Shape {
    // Abstract methods (har shape apna formula implement karega)
    public abstract double area();
    public abstract double perimeter();

    // Common method (sab shapes me same hoga)
    public void display() {
        System.out.println("This is a shape.");
    }
}
