public class Area {

    public double calculateArea(double side) {
        return side * side;
    }

    public double calculateArea(double length, double width) {
        return length * width;
    }

    public double calculateArea(double radius, boolean isCircle) {
        return Math.PI * radius * radius;
    }

    public double calculateArea(double base, double height, String shape) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {
        Area a = new Area();
        System.out.println(a.calculateArea(5));
        System.out.println(a.calculateArea(5,10));
        System.out.println(a.calculateArea(7, true));
        System.out.println(a.calculateArea(6,8,"triangle"));
    }
}
