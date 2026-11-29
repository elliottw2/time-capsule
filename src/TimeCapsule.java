import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class TimeCapsule {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> capsules = new ArrayList<>();

        boolean running = true;

        while (running) {
            System.out.println("\n===== TIME CAPSULE =====");
            System.out.println("1. Create a capsule");
            System.out.println("2. View capsules");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("Create capsule selected!");
            } else if (choice == 2) {
                System.out.println("View capsules selected!");
            } else if (choice == 3) {
                running = false;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }
}