package basics.string;


public class StringBuilderUse {
    public static void main(String[] args) {
        //String is immutable which means that once created, it cannot be changed.
        // StringBuilder is mutable which means that it can be changed after creation.

        String name = "Oliver";
        name.concat(" Carter");
        System.out.println("String name: " + name);
        //even thought we concatenated Carter to the name, the original name string is not changed (immutable)

        StringBuilder fullname = new StringBuilder();
        fullname.append("Oliver");
        fullname.append(" Carter");
        System.out.println(fullname);
        //with stringbuilder we can transform the original string fullname

        System.out.println("String fullname append 'Garcia': "
        + fullname.append(" Garcia"));
        System.out.println("StringBuilder reverse: "
        + fullname.reverse());
        System.out.println("StringBuilder insert: "
        + fullname.insert(fullname.length(), " Admin"));

        String forest = "Grand Canyon National Park";
        System.out.println();
        System.out.println("split() will split the string into String array based on the character given in parameter");
        String[] words = forest.split(" ");
        //It will split the string forest based on white spaces
        for(String w:words){
            System.out.println(w);
        }

        //Creating StringBuilder Objects
        StringBuilder strOne = new StringBuilder("Java");
        StringBuilder strTwo = new StringBuilder();
        strTwo.append("Python");

        // method will return length of strOne
        Integer length = strOne.length();

        //method will insert a new string to the original string
        strTwo.insert(0,"I love ");
        System.out.println(strTwo);

        // method will append 2.0
        strOne.append(9.0);
        System.out.println(strOne);

        //to print the capacity of object we use capacity()
        System.out.println(strOne.capacity());

        //this method will insert SE into strOne at specified position
        strOne.insert(length,"SE");
        System.out.println(strOne);

        //this method will create a string from start index till end index as specified
        String sub = strTwo.substring(4,9);
        System.out.println(sub);

        //this method can convert StringBuilder Object
        String str = strTwo.toString();
        System.out.println(str.getClass());

        // this method deletes characters from strOne based on the arguments specified
        //deletes from index 0 to 2
        strOne.delete(0,3);
        System.out.println(strOne);

    }
}
