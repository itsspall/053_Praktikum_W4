package exercise_1;

public class examp_cylinder {
    public static void main(String[] args) {
        // default radius=1.0, height=1.0
        cylinder c1 = new cylinder();

        // default radius=1.0, height=10.0
        cylinder c2 = new cylinder(10.0);

        // radius=2.0, height=10.0
        cylinder c3 = new cylinder(2.0, 10.0);

        // radius=3.0, height=5.0, color=blue
        cylinder c4 = new cylinder(3.0, 5.0, "blue");

        showCylinder("c1", c1);
        showCylinder("c2", c2);
        showCylinder("c3", c3);
        System.out.println(c4); // calls toString()
        System.out.println("c4 base area = " + c4.getBaseArea() + ", volume = " + c4.getVolume());
    }

    private static void showCylinder(String name, cylinder c) {
        System.out.println(name + ": radius=" + c.getRadius()
                + " height=" + c.getHeight()
                + " base area=" + c.getBaseArea()
                + " surface area=" + c.getArea()
                + " volume=" + c.getVolume());
    }
}
