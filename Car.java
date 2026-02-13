public class Car extends Vehicle {
    String fuelType;

    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);
        this.fuelType = fuelType;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Fuel Type: " + fuelType);
    }

    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Corolla", 2020, "Petrol");
        myCar.displayDetails();
    }
}
