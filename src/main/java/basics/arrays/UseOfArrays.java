package basics.arrays;

public class UseOfArrays {
    public static void main(String[] args){
        //declaration of an array
        int numberSet[] = new int[10];
        //this type of declaration is preferred
        int[] numberSet2 = new int[10];

        //creating, initializing and accessing an array
        int[] pizzaCost = new int[3];
        pizzaCost[0] = 100;
        pizzaCost[1] = 200;
        pizzaCost[2] = 300;

        //accessing elements using for each
        for(int cost: pizzaCost){
            System.out.println(cost);
        }

        //accessing elements using their index
        for(int j=0; j < pizzaCost.length; j++){
            System.out.println(pizzaCost[j]);
        }

        //multidimensional arrays
        //array of two dimensions with 3 rows and 3 columns
        int[][] matrix = new int[3][3];
        //filling the matrix
        System.out.println("Filling the matrix:");
        int num = 0;
        for(int j=0; j < matrix.length; j++){
            for(int k = 0; k < matrix[j].length; k++){
                matrix[j][k] = num;
                num++;
            }
        }

        System.out.println("Printing the matrix:");
        for(int j=0; j < matrix.length; j++){
            System.out.println();
            for(int k = 0; k < matrix[j].length; k++){
                System.out.print(matrix[j][k] + " ");
            }
        }

        //other way of filling a multidimensional array
        String[][] names = new String[][]{
                {"George", "Smith"},
                {"Olivia", "Johnson"},
                {"Liam", "Williams"}
        };

    }
}
