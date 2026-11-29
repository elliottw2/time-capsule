import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class TimeCapsule {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Capsule> capsules = new ArrayList<>();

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
                System.out.print("Enter capsule title: ");
                String title = scanner.nextLine();
                
                System.out.print("Enter your message: ");
                String message = scanner.nextLine();

                System.out.print("Enter unlock date (YYYY-MM-DD): ");
                String dateInput = scanner.nextLine();
                try {
                    LocalDate unlockDate = LocalDate.parse(dateInput);

                    Capsule capsule = new Capsule(title, message, unlockDate);
                    capsules.add(capsule);

                    System.out.println("Capsule created successfully!");
                } catch (Exception e) {
                    System.out.println("Invalid date. Please use YYYY-MM-DD format.");
                }
            } else if (choice == 2) {
                if (capsules.isEmpty()) {
                    System.out.println("You have no capsules");
                } else {
                    for (int i = 0; i < capsules.size(); i++) {
                        System.out.println("\nCapsule " + (i + 1));
                        System.out.println(capsules.get(i));
                    }
                }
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