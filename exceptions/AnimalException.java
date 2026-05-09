package farming.exceptions;

/**
 * Thrown when an invalid operation is performed on an animal.
 */
public class AnimalException extends FarmException {
    public AnimalException(String message) {
        super(message);
    }
}
