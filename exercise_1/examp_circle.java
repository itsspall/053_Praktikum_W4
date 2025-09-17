package exercise_1;

public class examp_circle {
    public static void main(String[] args) {
        circle c1 = new circle();
        System.out.println(c1);  // pakai toString()

        circle c2 = new circle(2.0);
        System.out.println("Area c2: " + c2.getArea());

        circle c3 = new circle(3.0, "blue");
        System.out.println(c3);
    }
}
