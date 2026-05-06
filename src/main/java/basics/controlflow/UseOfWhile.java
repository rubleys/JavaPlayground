package basics.controlflow;

//Observe how to obtain sum of all digits in a Number
public class UseOfWhile {
    public static void main(String[] args) {
        int inputNumber = 7865;     //Supply different inputs here
        int sumOfDigits = 0;
        int temp = 0;

        //con el While activo se ejecutan las acciones en cada iteración
        while (inputNumber > 0) {
            temp = inputNumber % 10;
            sumOfDigits += temp;
            inputNumber = inputNumber / 10;
        }

        System.out.println("Sum of digits are : " + sumOfDigits);
    }
}
