package exercise_1;
public class cylinder extends circle {
    private double height;

    public cylinder() {
        super();
        height = 1.0;
    }

    public cylinder(double height) {
        super();
        this.height = height;
    }

    public cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }

    public cylinder(double radius, double height, String color) {
        super(radius, color);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public double getBaseArea() {
        return super.getArea();
    }

    public double getVolume() {
        return super.getArea() * height;
    }

    @Override
    public double getArea() {
        double r = getRadius();
        return 2 * Math.PI * r * height + 2 * super.getArea();
    }

    @Override
    public String toString() {
        return "cylinder: subclass of " + super.toString() + ", height=" + height;
    }
}