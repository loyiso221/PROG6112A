import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CarRentalSystem system = new CarRentalSystem();

        while (true) {
            System.out.println("\n=== CAR RENTAL SYSTEM ===");
            System.out.println("(1) Add Car");
            System.out.println("(2) Rent Car");
            System.out.println("(3) Search Car");
            System.out.println("(4) Rental Report");
            System.out.println("(5) Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim(); // trim avoids space issues

            switch (choice) {
                case "1":
                    system.addCar();
                    break;
                case "2":
                    system.rentCar();
                    break;
                case "3":
                    system.searchCar();
                    break;
                case "4":
                    system.rentalReport();
                    break;
                case "5":
                    system.exitApp();
                    break;
                default:
                    System.out.println("❌ Invalid option. Please try again.");
            }
        }
    }
}
