
import java.time.LocalDate;
import java.time.Period;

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

    public void setTitle(String title) {
        this.title = title;
    }

    // Returns the capsule message
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


    // Returns the unlock date
    public LocalDate getUnlockDate() {
        return unlockDate;
    }
    
    // Sets the unlock date
    public void setUnlockDate(LocalDate unlockDate) {
        this.unlockDate = unlockDate;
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
            Period remaining = getTimeRemaining();
            return "Title: " + title + "\nUnlock date: " + unlockDate + "\nStatus: Locked" + "\nTime remaining: " + remaining.getYears() + " years, " + remaining.getMonths() + " months, " + remaining.getDays() + " days";
        }
    }

    // Calculates how much time remains until the capsule unlocks
    public Period getTimeRemaining() {
    if (isUnlocked()) {
        return Period.ZERO;
    }

    return Period.between(LocalDate.now(), unlockDate);
}
}
