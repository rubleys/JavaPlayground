package basics.arrays;

public class Pokemon {
    String name;
    int number;
    Pokemon(String name, int number) {
        this.name = name;
        this.number = number;
    }

    public void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Number: " + this.number);
    }
}
