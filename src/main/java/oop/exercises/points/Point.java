package oop.exercises.points;

public class Point {
    private double x;
    private double y;

    public double getX() {
        return x;
    }
    public void setX(double x) {
        this.x = x;
    }
    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    //Method to obtain distance of a point w.r.t origin
    public double distance(){
        //code here
        double originDistance;
        return originDistance = Math.sqrt(x*x + y*y);
    }

    //Method to obtain distance of a point w.r.t another point
    public double distance(Point point){
        //code here
        double pointsDistance;
        return pointsDistance = Math.sqrt(
                (point.getX() - this.x) * (point.getX() - this.x) + (point.getY() - this.y) * (point.getY() - this.y)
        );
    }
}
