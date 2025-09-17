package exercise_1;

/**
 * The circle class models a circle with a radius and color.
 */
public class circle {
    // private instance variables
    private double radius;
    private String color;

    // Constructors (overloaded)
    /** default constructor */
    public circle() {
        radius = 1.0;
        color = "red";
    }

    /** construct circle with given radius, default color */
    public circle(double r) {
        radius = r;
        color = "red";
    }

    /** construct circle with given radius and color */
    public circle(double r, String c) {
        radius = r;
        color = c;
    }

    // getters & setter
    public double getRadius() {
        return radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    /** Returns the area of this circle instance (base area) */
    public double getArea() {
        return radius * radius * Math.PI; // π r^2
    }

    @Override
    public String toString() {
        return "circle[radius=" + radius + ", color=" + color + "]";
    }
}