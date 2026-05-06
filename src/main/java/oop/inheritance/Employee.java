package oop.inheritance;

public class Employee {
    private int empNo;
    private String name;
    private String location;
    private double baseSalary;

    Employee(int empNo, String name, String location, double baseSalary) {
        this.empNo = empNo;
        this.name = name;
        this.location = location;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEmpNo() {
        return empNo;
    }

    public void setEmpNo(int empNo) {
        this.empNo = empNo;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public void displayDetails(){
        System.out.println("Employee details:");
        System.out.println("Employee number: " + empNo);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Base salary: " + baseSalary);
    }
}
