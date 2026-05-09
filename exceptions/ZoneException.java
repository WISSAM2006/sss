package farming.exceptions;

/**
 * Thrown when an invalid operation is performed on a zone.
 */
public class ZoneException extends FarmException {
    public ZoneException(String message) {
        super(message);
    }
}
