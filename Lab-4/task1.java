class Car {
    String brand;
    String model;
    double price;

    Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    void displayCar() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
}

public class task1 {
    public static void main(String[] args) {
        Car car1 = new Car("Jaguar", "Mark IV", 50000);

        car1.displayCar();
    }
}
