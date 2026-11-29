import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class TimeCapsule {

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        ArrayList<Capsule> capsules = new ArrayList<>();
        loadCapsules(capsules);
        notifyUnlockedCapsules(capsules);
        boolean running = true;


        while (running) {
            System.out.println("\n===== TIME CAPSULE =====");
            System.out.println("1. Create a capsule");
            System.out.println("2. View capsules");
            System.out.println("3. Edit a capsule");
            System.out.println("4. Exit");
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
                editCapsule(scanner, capsules);
            } else if (choice == 4) {
                saveCapsules(capsules);
                running = false;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }

    public static void saveCapsules(ArrayList<Capsule> capsules) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("capsules.txt"))) {
            for (Capsule capsule : capsules) {
                writer.println(capsule.getTitle() + "|" + capsule.getMessage() + "|" + capsule.getUnlockDate());
            }
        } catch (IOException e) {
            System.out.println("Error saving capsules.");
        }
    }

    public static void loadCapsules(ArrayList<Capsule> capsules) {
        try (BufferedReader reader = new BufferedReader(
                new FileReader("capsules.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length == 3) {
                    String title = parts[0];
                    String message = parts[1];
                    LocalDate unlockDate = LocalDate.parse(parts[2]);

                    Capsule capsule = new Capsule(title, message, unlockDate);
                    capsules.add(capsule);
                }
            }

        } catch (IOException e) {
            System.out.println("error in loading capsules");
        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("invalid date.");
        }
    }

    public static void notifyUnlockedCapsules(ArrayList<Capsule> capsules) {
        for (Capsule capsule : capsules) {
            if (capsule.isUnlocked()) {
                System.out.println("\n===== YOUR TIME CAPSULE IS READY! =====");
                System.out.println("You have a capsule to open: " + capsule.getTitle());
            }
        }
    }

    public static void editCapsule(Scanner scanner, ArrayList<Capsule> capsules) {
        if (capsules.isEmpty()) {
            System.out.println("You have no capsules to edit.");
            return;
        }

        System.out.println("Select a capsule to edit:");
        for (int i = 0; i < capsules.size(); i++) {
            System.out.println((i + 1) + ". " + capsules.get(i).getTitle());
        }

        int index = scanner.nextInt() - 1;
        scanner.nextLine();

        if (index < 0 || index >= capsules.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        Capsule capsule = capsules.get(index);

        System.out.print("Enter new title (leave blank to keep current): ");
        String newTitle = scanner.nextLine();
        if (!newTitle.isEmpty()) {
            capsule.setTitle(newTitle);
        }

        System.out.print("Enter new message (leave blank to keep current): ");
        String newMessage = scanner.nextLine();
        if (!newMessage.isEmpty()) {
            capsule.setMessage(newMessage);
        }

        System.out.print("Enter new unlock date (YYYY-MM-DD, leave blank to keep current): ");
        String newDateInput = scanner.nextLine();
        if (!newDateInput.isEmpty()) {
            try {
                LocalDate newUnlockDate = LocalDate.parse(newDateInput);
                capsule.setUnlockDate(newUnlockDate);
            } catch (Exception e) {
                System.out.println("Invalid date. Please use YYYY-MM-DD format.");
            }
        }

        System.out.println("Capsule updated successfully!");
    }
}