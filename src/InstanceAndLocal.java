public class InstanceAndLocal {

    int c = 2; // instance variable

    void multiplyTwoNumbers(int a, int b) {
        int c = 3; // local variable
        System.out.println(a+b+this.c);
    }
    public static void main(String[] args) {
        InstanceAndLocal ls = new InstanceAndLocal();
        ls.multiplyTwoNumbers(10,5);
    }
}
