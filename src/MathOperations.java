public class MathOperations {

    public int square(int num) {
        return num * num;
    }

    public int cube(int num) {
        return num * num * num;
    }

    public boolean isPositive(int num) {
        return num >= 0;
    }

    public void printTable(int num) {
        for(int i = 1; i <= 10; i++) {
            System.out.println(num + " * " + i + " = " + (num * i));
        }
    }

    public static void main(String[] args) {
        MathOperations math = new MathOperations();
        System.out.println(math.square(5));      // Should print: 25
        System.out.println(math.cube(3));        // Should print: 27
        System.out.println(math.isPositive(-5)); // Should print: false
        math.printTable(5);                      // Should print table of 5
    }

}
