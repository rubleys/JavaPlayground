package basics.controlflow;

//Observe how to obtain sum of all digits in a Number
public class UseOfDoWhile {
    public static void main(String[] args) {
        int inputNumber = 9654;     //Supply different inputs here
        int sumOfDigits = 0;
        int temp = 0;

        //se ejecuta la acción de do mientras el inputNumber > 0
        do {
            temp = inputNumber % 10;
            sumOfDigits += temp;
            inputNumber = inputNumber / 10;
        } while (inputNumber > 0);

        System.out.println("Sum of digits : " + sumOfDigits);
    }
}
