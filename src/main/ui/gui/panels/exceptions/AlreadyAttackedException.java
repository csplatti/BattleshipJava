package ui.gui.panels.exceptions;

// Exception thrown when player attacks square they have already attacked
public class AlreadyAttackedException extends Exception {
    private String message;

    // MODIFIES: this
    // EFFECTS: initializes message field
    public AlreadyAttackedException(String msg) {
        this.message = msg;
    }

    // EFFECTS: returns this.message
    @Override
    public String getMessage() {
        return this.message;
    }
}
