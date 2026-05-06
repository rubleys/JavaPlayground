package basics.wrapperclasses;

public class Wrapper {

    public static void main(String[] args) {
        //Wrapper classes are used to convert primitive data types into objects and vice versa.
        //The wrapper classes in Java are: Byte, Short, Integer, Long, Float, Double, Character, Boolean.

        int num = 10; // primitive data type
        Integer numObj = Integer.valueOf(num); // converting primitive to wrapper object
        System.out.println("Wrapper object: " + numObj);

        int num2 = numObj.intValue(); // converting wrapper object back to primitive
        System.out.println("Primitive value: " + num2);

        //Autoboxing and Unboxing
        Integer autoBoxedNum = num; // Autoboxing: automatic conversion of primitive to wrapper
        int unboxedNum = autoBoxedNum; // Unboxing: automatic conversion of wrapper to primitive
        System.out.println("Autoboxed Wrapper object: " + autoBoxedNum);
        System.out.println("Unboxed Primitive value: " + unboxedNum);

        //wrapper methods
        String strNum = "20";
        int parsedNum = Integer.parseInt(strNum); // converting String to primitive int
        System.out.println("Parsed primitive int: " + parsedNum);

        Integer phoneNumber = 55811597;
        Long phoneNo = phoneNumber.longValue();
    }
}
