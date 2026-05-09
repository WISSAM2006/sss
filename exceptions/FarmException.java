package farming.exceptions;

/**
 * Base exception for all Smart Farming system errors.
 */
public class FarmException extends Exception {
    public FarmException(String message) {
        super(message);
    }
    public FarmException(String message, Throwable cause) {
        super(message, cause);
    }
}
