package farming.interfaces;

import farming.exceptions.FarmException;

/**
 * Represents any entity that can be activated or suspended.
 * Both zones and sensors implement this interface.
 */
public interface Activatable {
    /**
     * Activates the entity, restoring it to normal operation.
     * @throws FarmException if activation fails
     */
    void activate() throws FarmException;

    /**
     * Suspends the entity, halting its operation.
     * @throws FarmException if suspension fails
     */
    void suspend() throws FarmException;
}
