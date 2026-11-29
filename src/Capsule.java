
import java.time.LocalDate;

public class Capsule {

    private String title;
    private String message;
    private LocalDate unlockDate;

    // Creates a new time capsule
    public Capsule(String title, String message, LocalDate unlockDate) {
        this.title = title;
        this.message = message;
        this.unlockDate = unlockDate;
    }

    // Returns the capsule title
    public String getTitle() {
        return title;
    }

    // Returns the capsule message
    public String getMessage() {
        return message;
    }

    // Returns the unlock date
    public LocalDate getUnlockDate() {
        return unlockDate;
    }

    // Checks whether the capsule is ready to open
    public boolean isUnlocked() {
        return !LocalDate.now().isBefore(unlockDate);
    }

    // Displays the capsule information
    @Override
    public String toString() {
        if (isUnlocked()) {
            return "Title: " + title + "\nMessage: " + message + "\nUnlocked!";
        } else {
            return "Title: " + title + "\nUnlock date: " + unlockDate + "\nStatus: Locked";
        }
    }
}
