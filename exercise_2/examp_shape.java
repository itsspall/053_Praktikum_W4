package exercise_2;

public class examp_shape {
    public static void main(String[] args) {
        shape s1 = new shape("red", false);
        System.out.println(s1);

        circle c1 = new circle(2.5, "blue", true);
        System.out.println(c1);
        System.out.println("Area = " + c1.getArea() + ", Perimeter = " + c1.getPerimeter());

        rectangle r1 = new rectangle(2.0, 4.0, "yellow", true);
        System.out.println(r1);
        System.out.println("Area = " + r1.getArea() + ", Perimeter = " + r1.getPerimeter());

        square sq1 = new square(5.0, "black", true);
        System.out.println(sq1);
        System.out.println("Area = " + sq1.getArea() + ", Perimeter = " + sq1.getPerimeter());
    }
}