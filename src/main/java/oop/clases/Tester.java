package oop.clases;

public class Tester {
    public static void main(String[] args) {
        Customer customer = new Customer();
        customer.displayCustomerName();
        customer.displayCustomerDetails();

        Customer customer1 = new Customer("K123","Katy",7865l,"21A, Downtown, LA");
        customer1.displayCustomerName();
        customer1.displayCustomerDetails();
    }
}
