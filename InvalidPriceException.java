/**
 * Thrown when a book price or intermediate calculated price is negative.
 */
public class InvalidPriceException extends IllegalArgumentException {

    public InvalidPriceException(String message) {
        super(message);
    }
}
