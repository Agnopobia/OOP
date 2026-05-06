/**
 * Represents a book with a name, price, and category.
 */
public class Book {

    private String name;
    private int price;
    private Category category;

    /**
     * @throws NullPointerException      if name or category is null
     * @throws IllegalArgumentException  if name is blank
     * @throws InvalidPriceException     if price is negative
     */
    public Book(String name, int price, Category category) {
        if (name == null) {
            throw new NullPointerException("Номын нэр null байж болохгүй.");
        }
        if (name.isBlank()) {
            throw new IllegalArgumentException(
                "Номын нэр хоосон байж болохгүй."
            );
        }
        if (price < 0) {
            throw new InvalidPriceException(
                "Номын үнэ сөрөг байж болохгүй. Одоогийн утга: " + price
            );
        }
        if (category == null) {
            throw new NullPointerException("Номын төрөл null байж болохгүй.");
        }
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }

    /**
     * Apply category discount rate.
     * @throws InvalidDiscountRateException if discountRate is not in [0.0, 1.0]
     */
    public int calculate(double discountRate) {
        if (discountRate < 0.0 || discountRate > 1.0) {
            throw new InvalidDiscountRateException(
                "Хөнгөлөлтийн хувь 0.0-с 1.0-ийн хооронд байх ёстой. Одоогийн утга: " +
                    discountRate
            );
        }
        return (int) (price * (1 - discountRate));
    }

    /**
     * Apply bulk-buy (5+ books) extra 5% discount.
     * @throws InvalidPriceException     if currentPrice is negative
     * @throws IllegalArgumentException  if boughtCount is negative
     */
    public int calculate(int currentPrice, int boughtCount) {
        if (currentPrice < 0) {
            throw new InvalidPriceException(
                "Одоогийн үнэ сөрөг байж болохгүй. Одоогийн утга: " +
                    currentPrice
            );
        }
        if (boughtCount < 0) {
            throw new IllegalArgumentException(
                "Худалдан авсан номын тоо сөрөг байж болохгүй. Одоогийн утга: " +
                    boughtCount
            );
        }
        if (boughtCount >= 5) {
            return (int) (currentPrice * 0.95);
        }
        return currentPrice;
    }

    /**
     * Subtract 2,000 T for books priced 30,000 T or more.
     * @throws InvalidPriceException if currentPrice is negative
     */
    public int calculate(int currentPrice) {
        if (currentPrice < 0) {
            throw new InvalidPriceException(
                "Одоогийн үнэ сөрөг байж болохгүй. Одоогийн утга: " +
                    currentPrice
            );
        }
        if (price >= 30_000) {
            return currentPrice - 2_000;
        }
        return currentPrice;
    }

    /**
     * Apply extra 5% if book belongs to a target category.
     * @throws NullPointerException      if targetCategoryName is null
     * @throws IllegalArgumentException  if targetCategoryName is blank
     * @throws InvalidPriceException     if currentPrice is negative
     */
    public int calculate(String targetCategoryName, int currentPrice) {
        if (targetCategoryName == null) {
            throw new NullPointerException(
                "Зорилтот төрлийн нэр null байж болохгүй."
            );
        }
        if (targetCategoryName.isBlank()) {
            throw new IllegalArgumentException(
                "Зорилтот төрлийн нэр хоосон байж болохгүй."
            );
        }
        if (currentPrice < 0) {
            throw new InvalidPriceException(
                "Одоогийн үнэ сөрөг байж болохгүй. Одоогийн утга: " +
                    currentPrice
            );
        }
        if (category.getName().equals(targetCategoryName)) {
            return (int) (currentPrice * 0.95);
        }
        return currentPrice;
    }

    /**
     * Make book free (every 3rd book rule).
     * @throws InvalidPriceException if currentPrice is negative
     */
    public int calculate(
        boolean makeFree,
        int currentPrice,
        boolean freeBookRule
    ) {
        if (currentPrice < 0) {
            throw new InvalidPriceException(
                "Одоогийн үнэ сөрөг байж болохгүй. Одоогийн утга: " +
                    currentPrice
            );
        }
        if (makeFree && freeBookRule) {
            return 0;
        }
        return currentPrice;
    }

    /**
     * Guard against negative prices.
     * final — ямар ч хүү класс энэ аюулгүйн шалгалтыг дарж тодорхойлж болохгүй.
     * @throws IllegalArgumentException if checkNegative is not 'n'
     */
    public final int calculate(char checkNegative, int currentPrice) {
        if (checkNegative != 'n') {
            throw new IllegalArgumentException(
                "Шалгах тэмдэгт 'n' байх ёстой. Одоогийн утга: '" +
                    checkNegative +
                    "'"
            );
        }
        if (currentPrice < 0) {
            return 0;
        }
        return currentPrice;
    }
}
