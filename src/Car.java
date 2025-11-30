public class Car {
    String brand;
    int price;

    public Car(String brand, int price) {
        this.brand = brand;
        this.price = price;
    }

    public void displayInfo(){
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Car c1 = new Car("McLaren", 1500000);
        Car c2 = new Car("Aston Martin", 50000000);

        c1.displayInfo();
        c2.displayInfo();
    }
}
