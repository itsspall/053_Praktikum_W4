package exercise_1;
public class circle {
    private double radius;
    private String color;

    public circle() {
        radius = 1.0;
        color = "red";
    }

    public circle(double r) {
        radius = r;
        color = "red";
    }

    public circle(double r, String c) {
        radius = r;
        color = c;
    }

    public double getRadius() {
        return radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getArea() {
        return radius * radius * Math.PI; // π r^2
    }

    @Override
    public String toString() {
        return "circle[radius=" + radius + ", color=" + color + "]";
    }
}
