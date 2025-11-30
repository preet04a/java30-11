public class MethodPrac {
    public static int findLargest(int a, int b) {
        if(a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        int largestValue = findLargest(123,653);
        System.out.println("The largest number is: " + largestValue);
    }
}
