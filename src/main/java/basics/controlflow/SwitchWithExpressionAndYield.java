package basics.controlflow;

public class SwitchWithExpressionAndYield {
    public static void main (String [] args) {
    String stream="JAVA";
    String ide = switch(stream) {
    case "JAVA" -> { yield "Eclipse, IntelliJ IDEA"; }
    case "SAP" -> { yield "SAP Web IDE, SAP ABAP Development Tools "; }
    default -> {
        yield "Not applicable";//line 1
        //throw new IllegalArgumentException("Not applicable");//line 2
    }
        };
    System.out.println("IDE for "+stream+" stream: "+ide);
}
}

