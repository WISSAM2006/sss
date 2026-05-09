package farming.exceptions;

/**
 * Thrown when a sensor operation fails (e.g., reading from a suspended sensor).
 */
public class SensorException extends FarmException {
    public SensorException(String message) {
        super(message);
    }
}
