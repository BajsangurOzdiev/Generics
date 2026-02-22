package stack;
/**
 * Exception thrown when trying to pop or peek
 * from an empty stack.
 */
public class StackEmptyException extends Exception {
    /**
     * Creates a new StackEmptyException with a message.
     * @param message The error message.
     */
    public StackEmptyException(String message) {
        super(message);
    }
}
