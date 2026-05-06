package basics.accessmodifiers.package2;

import basics.accessmodifiers.package1.Student;

public class Tester {
    public static void main(String[] args) {
        Student student = new Student(101, "John Doe", 400, 500);
        StudentDetails studentDetails = new StudentDetails();
        studentDetails.displayStudentDetails(student);
        studentDetails.calculatePercentage(student);
    }
}
