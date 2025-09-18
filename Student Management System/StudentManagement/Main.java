package StudentManagement;
public class Main {
    public static void main(String[] args) {
        // Create courses
        Course c1 = new Course("Mathematics", "MTH101");
        Course c2 = new Course("Programming", "CS102");
        Course c3 = new Course("Physics", "PHY103");

        // Create student
        Student s1 = new Student("Aleena", "S001");
        s1.enrollCourse(c1);
        s1.enrollCourse(c2);

        Student s2 = new Student("Sara", "S002");
        s2.enrollCourse(c3);

        // Student List
        StudentList studentList = new StudentList();
        studentList.addStudent(s1);
        studentList.addStudent(s2);

        // Display Students
        System.out.println(studentList);

        // Search student
        System.out.println("Search by Name (Sara): " + studentList.searchByName("Sara"));

        // Sort students
        studentList.sortByName();
        System.out.println("Sorted by Name:\n" + studentList);
    }
}