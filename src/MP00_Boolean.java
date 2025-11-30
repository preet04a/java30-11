public class MP00_Boolean {
    public static boolean isEven(int num) {
        if(num % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        boolean isEvenV = isEven(536);
        System.out.println("Is the number even? " + isEvenV);
    }
}
