package Student;
public class Main5 {
    public static void main(String[] args) {
        double[] marks1 = {85, 90, 78};
        double[] marks2 = {45, 50, 55};

        Student s1 = new Student("Aleena", 101, marks1);
        Student s2 = new Student("Sara", 102, marks2);

        System.out.println(s1);
        System.out.println(s2);

        // Copy constructor test
        Student s3 = new Student(s1);
        System.out.println("Copy of s1 -> " + s3);
    }
}
