package oop.inheritance;

public class Tester {

    public static void main(String[] args) {
        TempEmployee Juan = new TempEmployee(101, "Juan Dela Cruz", "Manila", 50000.0, 6);
        Juan.displayDetails();
        Juan.totalPayment(Juan.getBaseSalary());
    }
}
