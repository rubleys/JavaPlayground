package oop.methodoverriding;

//child class with method display that overrides the method in the parent class
public class RegularCustomer extends Customer{

    @Override
    public void display() {
        System.out.println("A regular customer has come");
    }
}