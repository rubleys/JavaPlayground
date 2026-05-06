package basics.controlflow;

//Observe the output for different values of customerType
public class UseOfSwitch {
    public static void main(String[] args) {
        double discount;
        String customerType = "Premium";
        //the result depends on the customerType
        switch (customerType) {
            case "Regular":
                discount = 5;
                break;
            case "Premium":
                discount = 10;
                break;
            default:
                discount = 0;
                break;
        }
        System.out.println("Customer has got discount of " + discount + "%");
    }
}