package oop.methodoverriding;

//child class with method display that overrides the method in the parent class
public class PremiumCustomer extends Customer {
    @Override
    public void display() {
        System.out.println("A premium customer has come");
    }
}