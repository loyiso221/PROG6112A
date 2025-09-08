import java.util.ArrayList;
import java.util.Scanner;

class CarRentalSystem {
    private ArrayList<Car> cars = new ArrayList<>();
    private ArrayList<Rental> rentals = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Add a new car
    public void addCar() {
        System.out.println("\n--- Add a New Car ---");
        System.out.print("Enter Car ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Brand: ");
        String brand = scanner.nextLine();
        System.out.print("Enter Model: ");
        String model = scanner.nextLine();
        System.out.print("Enter Daily Rate: ");
        double rate = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter Seats: ");
        int seats = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Fuel Type: ");
        String fuelType = scanner.nextLine();

        cars.add(new Car(id, brand, model, rate, seats, fuelType));
        System.out.println("✅ Car added successfully!");
    }

    // Rent a car
    public void rentCar() {
        System.out.println("\n--- Rent a Car ---");
        System.out.print("Enter Rental ID: ");
        String rentalId = scanner.nextLine();
        System.out.print("Enter Car ID: ");
        String carId = scanner.nextLine();
        System.out.print("Enter Customer Name: ");
        String customer = scanner.nextLine();
        System.out.print("Enter Number of Days: ");
        int days = Integer.parseInt(scanner.nextLine());

        for (Car c : cars) {
            if (c.getId().equals(carId)) {
                Rental rental = new Rental(rentalId, c, customer, days);
                rentals.add(rental);
                System.out.println("✅ Rental created successfully!");
                System.out.println("Total Cost: R" + rental.getTotalCost());
                return;
            }
        }
        System.out.println("❌ Car not found!");
    }

    // Search for a car
    public void searchCar() {
        System.out.println("\n--- Search for a Car ---");
        System.out.print("Enter Car ID to search: ");
        String id = scanner.nextLine();

        for (Car c : cars) {
            if (c.getId().equals(id)) {
                System.out.println("✅ Car Found: "
                        + c.getBrand() + " " + c.getModel()
                        + " | Rate: R" + c.getDailyRate() + "/day"
                        + " | Seats: " + c.getSeats()
                        + " | Fuel: " + c.getFuelType());
                return;
            }
        }
        System.out.println("❌ Car not found!");
    }

    // Print rental report
    public void rentalReport() {
        System.out.println("\n===== RENTAL REPORT =====");
        if (rentals.isEmpty()) {
            System.out.println("No rentals yet.");
        } else {
            for (Rental r : rentals) {
                System.out.println("Rental ID: " + r.getRentalId()
                        + " | Customer: " + r.getCustomerName()
                        + " | Car: " + r.getCar().getBrand() + " " + r.getCar().getModel()
                        + " | Days: " + r.getDays()
                        + " | Total: R" + r.getTotalCost());
            }
        }
    }

    // Exit program
    public void exitApp() {
        System.out.println("Exiting Car Rental System... Goodbye!");
        System.exit(0);
    }
}
