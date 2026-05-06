package oop.methodoverloading;

public class VariableArguments {

    //method to calculate the sum of a variable number of integers
    public int sum(int... numbers){
        int total = 0;
        for(int number : numbers){
            total += number;
        }
        return total;
    }

    public static void main(String[] args){
        VariableArguments variableArguments = new VariableArguments();

        int sum1 = variableArguments.sum(1, 2, 3);
        int sum2 = variableArguments.sum(4, 5);
        int sum3 = variableArguments.sum(6);

        System.out.println("Sum of 1, 2, 3: " + sum1);
        System.out.println("Sum of 4, 5: " + sum2);
        System.out.println("Sum of 6: " + sum3);
    }
}
