public class RationalNumber {
    private int numerator;
    private int denominator;

    // Constructor
    public RationalNumber(int num, int den) {
        if (den == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero.");
        }
        this.numerator = num;
        this.denominator = den;
        simplify();
    }

    // Add two rational numbers
    public RationalNumber add(RationalNumber other) {
        int lcm = findLCM(this.denominator, other.denominator);
        int num1 = this.numerator * (lcm / this.denominator);
        int num2 = other.numerator * (lcm / other.denominator);
        return new RationalNumber(num1 + num2, lcm);
    }

    // Subtract two rational numbers
    public RationalNumber subtract(RationalNumber other) {
        int lcm = findLCM(this.denominator, other.denominator);
        int num1 = this.numerator * (lcm / this.denominator);
        int num2 = other.numerator * (lcm / other.denominator);
        return new RationalNumber(num1 - num2, lcm);
    }

    // Find GCD (Greatest Common Divisor)
    public int findGCD(int a, int b) {
        if (b == 0) return a;
        return findGCD(b, a % b);
    }

    // Find LCM (Least Common Multiple)
    public int findLCM(int a, int b) {
        return (a * b) / findGCD(a, b);
    }

    // Simplify the fraction
    public void simplify() {
        int gcd = findGCD(Math.abs(numerator), Math.abs(denominator));
        numerator /= gcd;
        denominator /= gcd;
        if (denominator < 0) { // keep denominator positive
            numerator = -numerator;
            denominator = -denominator;
        }
    }

    // toString method
    @Override
    public String toString() {
        if (denominator == 1) return String.valueOf(numerator);
        return numerator + "/" + denominator;
    }
}