package farming.interfaces;

/**
 * Represents any entity capable of generating a status report.
 */
public interface Reportable {
    /**
     * Generates a human-readable status report.
     * @return the report as a String
     */
    String generateReport();
}
