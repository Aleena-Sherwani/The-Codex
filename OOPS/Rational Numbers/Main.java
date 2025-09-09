public class Main{ 
    public static void main(String[] args) {
        RationalNumber r1 = new RationalNumber(2, 3);
        RationalNumber r2 = new RationalNumber(4, 5);

        System.out.println("R1 = " + r1);
        System.out.println("R2 = " + r2);

        RationalNumber sum = r1.add(r2);
        RationalNumber diff = r1.subtract(r2);

        System.out.println("Sum = " + sum);
        System.out.println("Difference = " + diff);
    }
}
