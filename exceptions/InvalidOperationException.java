package farming.exceptions;

/**
 * Thrown when an operation is not allowed in the current state.
 */
public class InvalidOperationException extends FarmException {
    public InvalidOperationException(String message) {
        super(message);
    }
}
