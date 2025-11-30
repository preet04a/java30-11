public class Counter {

    int instanceCount = 0;
    static int totalCount = 0;

    public void incrementInstance() {
        instanceCount++;
    }

    public static void incrementTotal() {
        totalCount++;
    }

    public void displayInstanceCount() {
        System.out.println(instanceCount);
    }

    public static void displayTotalCount() {
        System.out.println(totalCount);
    }

    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();

        c1.incrementInstance();
        c1.incrementInstance();
        c2.incrementInstance();


        Counter.incrementTotal();
        Counter.incrementTotal();
        Counter.incrementTotal();

        c1.displayInstanceCount();  // Should print: 2
        c2.displayInstanceCount();  // Should print: 1
        Counter.displayTotalCount(); // Should print: 3
    }
}
