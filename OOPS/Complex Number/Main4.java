public class Main4 {
    public static void main(String[] args) {
        Complex c1 = new Complex(3, 4);   // 3 + 4i
        Complex c2 = new Complex(1, -2);  // 1 - 2i

        Complex sum = c1.add(c2);
        Complex product = c1.multiply(c2);

        System.out.println("c1 = " + c1);
        System.out.println("c2 = " + c2);
        System.out.println("Sum = " + sum);
        System.out.println("Product = " + product);
        System.out.println("Magnitude of c1 = " + c1.magnitude());
    }
}
