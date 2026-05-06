package oop.exercises.points;

public class PointTester {
    public static void main(String[] args) {
        // Create some points
        Point point1 = new Point(2,3);
        Point point2 = new Point(5,6);

        System.out.println("The distance of p1 from p2 is " + point1.distance(point2));
        System.out.println("The distance of p1 from the origin is " + point1.distance());
    }
}

