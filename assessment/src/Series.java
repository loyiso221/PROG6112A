import java.util.ArrayList;
import java.util.Scanner;

class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // 1. Capture a new series
    public void CaptureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("====================");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine().trim();

        // Prevent duplicate IDs
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.println("A series with this ID already exists!");
                return;
            }
        }

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine().trim();

        int age;
        while (true) {
            System.out.print("Enter the series age restriction (2 - 18): ");
            try {
                age = Integer.parseInt(scanner.nextLine());
                if (age >= 2 && age <= 18) {
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
            }
        }

        int episodes;
        while (true) {
            try {
                System.out.print("Enter the number of episodes: ");
                episodes = Integer.parseInt(scanner.nextLine());
                if (episodes > 0) {
                    break;
                } else {
                    System.out.println("Number of episodes must be greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number for episodes.");
            }
        }

        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);

        System.out.println("Series processed successfully!!!");
    }

    // 2. Search for a series
    public void SearchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String id = scanner.nextLine().trim();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.println("====================");
                System.out.println("SERIES ID: " + s.SeriesId);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
                System.out.println("====================");
                return;
            }
        }
        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    // 3. Update a series
    public void UpdateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String id = scanner.nextLine().trim();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Enter the new series name: ");
                s.SeriesName = scanner.nextLine().trim();

                int age;
                while (true) {
                    System.out.print("Enter the new series age restriction (2 - 18): ");
                    try {
                        age = Integer.parseInt(scanner.nextLine());
                        if (age >= 2 && age <= 18) {
                            break;
                        } else {
                            System.out.println("You have entered an incorrect series age!!!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("You have entered an incorrect series age!!!");
                    }
                }
                s.SeriesAge = age;

                int episodes;
                while (true) {
                    try {
                        System.out.print("Enter the new number of episodes: ");
                        episodes = Integer.parseInt(scanner.nextLine());
                        if (episodes > 0) {
                            break;
                        } else {
                            System.out.println("Number of episodes must be greater than 0.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number for episodes.");
                    }
                }
                s.SeriesNumberOfEpisodes = episodes;

                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    // 4. Delete a series
    public void DeleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String id = scanner.nextLine().trim();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Are you sure you want to delete series " + id + "? (yes/no): ");
                String confirm = scanner.nextLine().trim();
                if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(s);
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                } else {
                    System.out.println("Delete operation cancelled.");
                }
                return;
            }
        }
        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    // 5. Print report
    public void SeriesReport() {
        System.out.println("\n===== SERIES REPORT =====");
        if (seriesList.isEmpty()) {
            System.out.println("No series found.");
        } else {
            int count = 1;
            for (SeriesModel s : seriesList) {
                System.out.println("Series " + count++);
                System.out.println("-------------------------");
                System.out.println("SERIES ID: " + s.SeriesId);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
                System.out.println();
            }
        }
    }

    // 6. Exit
    public void ExitSeriesApplication() {
        System.out.println("\nExiting application... Goodbye!");
        System.exit(0);
    }
}
