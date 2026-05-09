package farming.exceptions;

/**
 * Thrown when attempting to add an entity that already exists in the system.
 */
public class DuplicateEntityException extends FarmException {
    public DuplicateEntityException(String entityType, String identifier) {
        super(entityType + " with identifier '" + identifier + "' already exists.");
    }
}
