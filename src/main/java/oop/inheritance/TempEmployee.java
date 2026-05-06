package oop.inheritance;

public class TempEmployee extends Employee {
    private int servicePeriod;

    TempEmployee(int empNo, String name, String location, double baseSalary, int servicePeriod) {
        super(empNo, name, location, baseSalary);
        this.servicePeriod = servicePeriod;
    }

    public int getServicePeriod() {
        return servicePeriod;
    }
    public void setServicePeriod(int servicePeriod) {
        this.servicePeriod = servicePeriod;
    }

    public void totalPayment(double baseSalary) {
        double totalPayment = baseSalary * servicePeriod;
        System.out.println("Total payment for " + getName() + " is: " + totalPayment);
    }
}
