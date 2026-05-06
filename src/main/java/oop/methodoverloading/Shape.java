package oop.methodoverloading;

public class Shape {

    //contains different methods to obtain the area of different
    //shapes
    public float calculateArea(float radius){
        return 3.14f * radius * radius;
    }

    public float calculateArea(float length, float breadth){
        return length * breadth;
    }

    public static void main(String[] args){
        Shape shape = new Shape();

        float circleArea = shape.calculateArea(1.7f);
        float rectangleArea = shape.calculateArea(2.5f, 3.4f);

        System.out.println("Area of circle: " + circleArea);
        System.out.println("Area of rectangle: " + rectangleArea);
    }
}
