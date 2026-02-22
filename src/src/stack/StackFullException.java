package stack;
/**
 * Exception thrown when trying to push an element
 * into a full stack.
 */
public class StackFullException extends Exception {

    /**
     * Creates a new StackFullException with a message.
     * @param message The error message.
     */
    public StackFullException(String message) {
        super(message);
    }
}
