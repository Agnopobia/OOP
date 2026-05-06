/**
 * Thrown when a discount rate is not within the valid range [0.0, 1.0].
 */
public class InvalidDiscountRateException extends IllegalArgumentException {

    public InvalidDiscountRateException(String message) {
        super(message);
    }
}
