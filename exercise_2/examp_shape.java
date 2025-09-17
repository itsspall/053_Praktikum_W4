package exercise_2;

public class examp_shape {
    public static void main(String[] args) {
        shape s1 = new shape("red", false);
        System.out.println("=== Shape ===");
        System.out.println(s1);
        System.out.println("----------------");

        circle c1 = new circle(2.5, "blue", true);
        System.out.println("=== Circle ===");
        System.out.println(c1);
        System.out.println("Area      = " + c1.getArea());
        System.out.println("Perimeter = " + c1.getPerimeter());
        System.out.println("----------------");

        rectangle r1 = new rectangle(2.0, 4.0, "yellow", true);
        System.out.println("=== Rectangle ===");
        System.out.println(r1);
        System.out.println("Area      = " + r1.getArea());
        System.out.println("Perimeter = " + r1.getPerimeter());
        System.out.println("----------------");

        square sq1 = new square(5.0, "black", true);
        System.out.println("=== Square ===");
        System.out.println(sq1);
        System.out.println("Area      = " + sq1.getArea());
        System.out.println("Perimeter = " + sq1.getPerimeter());
        System.out.println("----------------");
    }
}