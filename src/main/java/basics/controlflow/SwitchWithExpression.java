package basics.controlflow;

public class SwitchWithExpression {
    public static void main (String[] args) {
        String cardType = "Premium";
        //el valor de creditScore depende del cardType
        int creditScore = switch (cardType) {
            case "Premium"-> 750;
            case "Commercial","business" -> 600;
            default -> throw new IllegalArgumentException("Invalid card:   " + cardType);
        };
        System.out.println("Your card type is : " +cardType+" and your credit Score is : "+creditScore);
    }
}

