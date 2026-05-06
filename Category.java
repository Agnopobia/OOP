/**
 * Represents a book category with an associated discount rate.
 */
public class Category {

    private String name;
    private double discountRate;

    /**
     * @throws NullPointerException          if name is null
     * @throws IllegalArgumentException      if name is blank
     * @throws InvalidDiscountRateException  if discountRate is not in [0.0, 1.0]
     */
    public Category(String name, double discountRate) {
        if (name == null) {
            throw new NullPointerException("Төрлийн нэр null байж болохгүй.");
        }
        if (name.isBlank()) {
            throw new IllegalArgumentException(
                "Төрлийн нэр хоосон байж болохгүй."
            );
        }
        if (discountRate < 0.0 || discountRate > 1.0) {
            throw new InvalidDiscountRateException(
                "Хөнгөлөлтийн хувь 0.0-с 1.0-ийн хооронд байх ёстой. Одоогийн утга: " +
                    discountRate
            );
        }
        this.name = name;
        this.discountRate = discountRate;
    }

    public String getName() {
        return name;
    }

    public double getDiscountRate() {
        return discountRate;
    }
}
