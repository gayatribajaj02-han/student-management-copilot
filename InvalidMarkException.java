/**
 * Thrown when a student mark is outside the valid range.
 */
public class InvalidMarkException extends Exception {
    public InvalidMarkException(String message) {
        super(message);
    }
}
