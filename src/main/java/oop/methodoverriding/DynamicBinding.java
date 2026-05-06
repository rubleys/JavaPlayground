package oop.methodoverriding;

public class DynamicBinding {

    public static void main(String[] args) {
        RegularCustomer regCust1 = new RegularCustomer();
        RegularCustomer regCust2 = new RegularCustomer();
        PremiumCustomer premCust1 = new PremiumCustomer();
        Customer premiumCust2 = new PremiumCustomer();
        Customer customer = new Customer();

        showCustomerDetails(regCust1);
        showCustomerDetails(premCust1);
        showCustomerDetails(regCust2);
        showCustomerDetails(premiumCust2);
        showCustomerDetails(customer);
    }

    public static void showCustomerDetails(Customer customer) {
        customer.display();
    }
}