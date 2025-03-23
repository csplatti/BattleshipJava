package ui.panels.Exceptions;

// Exception thrown when player attacks square they have already attacked
public class AlreadyAttackedException extends Exception {
    private String message;

    public AlreadyAttackedException(String msg) {
        this.message = msg;
    }

    @Override
    public String getMessage() {
        return this.message;
    }
}
