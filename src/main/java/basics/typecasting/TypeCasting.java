package basics.typecasting;

public class TypeCasting {

    public static void main(String[] args) {
        // Implicit Type Casting (Widening)
        int num = 100;
        double doubleNum = num; // int to double
        System.out.println("Implicit Type Casting (Widening): " + doubleNum);

        // Explicit Type Casting (Narrowing)
        double pi = 3.14159;
        int intPi = (int) pi; // double to int
        System.out.println("Explicit Type Casting (Narrowing): " + intPi);
    }
}
