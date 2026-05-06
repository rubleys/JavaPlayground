package basics.string;

public class StringMethods {

    public static void main(String[] args){
        //Create new strings
        String greet = "Hello";
        //this one is noted as redundant, but it's a legal way to create a new string
        String goodbye = new String("See you");

        System.out.println("String greet: " + greet);
        System.out.println("String goodbye: " + goodbye);
        System.out.println("Strings concatenated(greet + goodbye): " + greet.concat(goodbye));
        System.out.println("String (greet) length: " + greet.length());
        System.out.println("String comparison using equals (case sensitive) and String hello: "
                + greet.equals("hello"));
        System.out.println("String comparison using equals (case sensitive) and String hello: "
                + greet.equals("Hello"));
        System.out.println("String comparison using equalsIgnoreCase (case insensitive) and String hello: "
                + greet.equalsIgnoreCase("hello"));
        System.out.println("String replacement of character. Replace l with r in greet string: "
        + greet.replace("l", "r"));
        System.out.println("String transformation. Showing greet stirng un uppercase: "
        + greet.toUpperCase());
        //the end index is applied as a lower to
        System.out.println("Substring from index 1 to 3 from greet string: "
        + greet.substring(1, 4));




    }
}
