package Student;
public class Student {
    private String name;
    private int rollNo;
    private double[] marks; // multiple subjects ke liye

    // Default constructor
    public Student() {
        this.name = "Unknown";
        this.rollNo = 0;
        this.marks = new double[0]; // empty array
    }

    // Parameterized constructor
    public Student(String name, int rollNo, double[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    // Copy constructor
    public Student(Student s) {
        this.name = s.name;
        this.rollNo = s.rollNo;
        this.marks = s.marks.clone(); // deep copy
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setMarks(double[] marks) {
        this.marks = marks;
    }

    // Getters

     public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

     public double[] getMarks() {
        return marks;
    }

    // Calculate average marks
    public double calculateAverage() {
        if (marks.length == 0) return 0;
        double sum = 0;
        for (double m : marks) {
            sum += m;
        }
        return sum / marks.length;
    }

    // Calculate grade
    public String calculateGrade() {
        double avg = calculateAverage();
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "F";
    }

    // To string
    @Override
    public String toString() {
        return "Name: " + name + ", Roll No: " + rollNo +
               ", Average: " + calculateAverage() +
               ", Grade: " + calculateGrade();
    }
}
