package datastructures;

public class Array {

    public static void main(String[] args){

        int[] arrayOfNumbers = new int[5];
        arrayOfNumbers[0] = 1;
        arrayOfNumbers[1] = 2;
        arrayOfNumbers[2] = 3;
        arrayOfNumbers[3] = 4;
        arrayOfNumbers[4] = 5;

        for(int number: arrayOfNumbers){
            System.out.println(number);
        }

        arrayOfNumbers[2] = 10; // Update the value at index 2
        for(int number: arrayOfNumbers){
            System.out.println(number);
        }
    }
}
