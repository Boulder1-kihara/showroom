import java.util.Scanner;

public class Showroom {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Vehicle Details:");
        System.out.print("Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Year: ");
        int year = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Fuel Type: ");
        String fuelType = scanner.nextLine();

        Car car = new Car(brand, model, year, fuelType);

        System.out.println("\n--- Vehicle Details ---");
        car.displayDetails();

        scanner.close();
    }
}
