package farming.exceptions;

/**
 * Thrown when a requested entity cannot be found in the system.
 */
public class EntityNotFoundException extends FarmException {
    public EntityNotFoundException(String entityType, String identifier) {
        super(entityType + " with identifier '" + identifier + "' was not found.");
    }
}
