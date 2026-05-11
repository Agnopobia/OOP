/**
 * Цахим ном — Book-оос удамшиж, Downloadable интерфейсийг хэрэгжүүлнэ.
 *
 * Book-оос ялгарах онцлог дүрмүүд:
 *   - Төрлийн хөнгөлөлт дээр нэмэлт 10% (EBOOK_EXTRA_DISCOUNT)
 *   - Bulk хөнгөлөлт 3+ номоос эхэлнэ (Book-д 5+)
 *   - Үнэтэй номын хасалт: 20 000T-с дээш бол -1 000T (Book-д 30 000T / -2 000T)
 */
public class EBook extends Book implements Downloadable {

    // ── Статик тогтмолууд (BookStore мессеж гаргахад ашиглана) ──
    public static final double EBOOK_EXTRA_DISCOUNT = 0.10;
    public static final int BULK_THRESHOLD = 3;
    public static final int EXPENSIVE_THRESHOLD = 20_000;
    public static final int EXPENSIVE_DEDUCTION = 1_000;

    // ── B. Өөрийн онцлог өгөгдөл ────────────────────────────────
    private final String fileFormat; // "PDF", "EPUB", "MOBI"
    private final String downloadUrl;
    private final double fileSizeMB;
    private final double rating; // 1.0 – 5.0

    // ── D. Байгуулагч 1 — бүх талбарыг авна ────────────────────
    /**
     * super(...)  — Book-ийн байгуулагчийг дуудаж name, price, category тохируулна.
     * @throws IllegalArgumentException  fileFormat/downloadUrl хоосон, fileSizeMB <= 0
     * @throws InvalidDiscountRateException  rating хүрээнээс гарвал
     */
    public EBook(
        String name,
        int price,
        Category category,
        String fileFormat,
        String downloadUrl,
        double fileSizeMB,
        double rating
    ) {
        super(name, price, category);
        if (fileFormat == null || fileFormat.isBlank()) {
            throw new IllegalArgumentException(
                "Файлын формат хоосон байж болохгүй."
            );
        }
        if (downloadUrl == null || downloadUrl.isBlank()) {
            throw new IllegalArgumentException(
                "Татах холбоос хоосон байж болохгүй."
            );
        }
        if (fileSizeMB <= 0) {
            throw new IllegalArgumentException(
                "Файлын хэмжээ 0-с их байх ёстой. Одоогийн утга: " + fileSizeMB
            );
        }
        if (rating < 1.0 || rating > 5.0) {
            throw new IllegalArgumentException(
                "Үнэлгээ 1.0-с 5.0-ийн хооронд байх ёстой. Одоогийн утга: " +
                    rating
            );
        }
        this.fileFormat = fileFormat;
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
        this.rating = rating;
    }

    // ── D. Байгуулагч 2 — үнэлгээгүй бол 4.0 гэж тооцно ───────
    /** this(...) — байгуулагч 1-ийг дуудна. */
    public EBook(
        String name,
        int price,
        Category category,
        String fileFormat,
        String downloadUrl,
        double fileSizeMB
    ) {
        this(name, price, category, fileFormat, downloadUrl, fileSizeMB, 4.0);
    }

    // ── D. Байгуулагч 3 — зөвхөн үндсэн мэдээлэл ───────────────
    /** this(...) — байгуулагч 2-ийг дуудна. Формат=PDF, хэмжээ=5MB. */
    public EBook(String name, int price, Category category) {
        this(name, price, category, "PDF", "https://library.mn/download", 5.0);
    }

    // ── Downloadable интерфейсийн хэрэгжүүлэлт ──────────────────
    @Override
    public String getDownloadUrl() {
        return downloadUrl;
    }

    @Override
    public double getFileSizeMB() {
        return fileSizeMB;
    }

    /**
     * Номыг татах.
     * this.getName() — эцгийн getName()-ийг this-ээр дуудна.
     * getDownloadSummary() — Downloadable интерфейсийн default үйлдэл.
     */
    @Override
    public void download() {
        System.out.println("  Татаж байна: \"" + this.getName() + "\"");
        System.out.println("    " + getDownloadSummary());
        System.out.println("  Амжилттай татагдлаа.");
    }

    // ── B. Өөрийн онцлог үйлдэл ─────────────────────────────────
    public String getFileFormat() {
        return fileFormat;
    }

    public double getRating() {
        return rating;
    }

    /** Цахим номын товч мэдээллийг хэвлэнэ. */
    public void preview() {
        System.out.printf(
            "  [Урьдчилан харах] \"%s\" — %s | %.1fMB | %.1f/5.0%n",
            this.getName(),
            fileFormat,
            fileSizeMB,
            rating
        );
    }

    /** Тэргэнд харуулах дэлгэрэнгүй мэдээлэл. */
    public void printEBookInfo(String currency) {
        System.out.println("  [Цахим ном]");
        System.out.printf("    %-10s: %s%n", "Нэр", this.getName());
        System.out.printf(
            "    %-10s: %d%s%n",
            "Үнэ",
            this.getPrice(),
            currency
        );
        System.out.printf(
            "    %-10s: %s%n",
            "Төрөл",
            this.getCategory().getName()
        );
        System.out.printf(
            "    %-10s: %s | %.1fMB | %.1f★%n",
            "Файл",
            fileFormat,
            fileSizeMB,
            rating
        );
        System.out.printf("    %-10s: %s%n", "Холбоос", downloadUrl);
    }

    // ── C. Эцгийн үйлдлийг override хийх ───────────────────────

    /**
     * Override 1: төрлийн хөнгөлөлт + цахим нэмэлт 10%.
     * super.calculate(discountRate) — Book-ийн тооцоог эхлээд хийнэ.
     */
    @Override
    public int calculate(double discountRate) {
        if (discountRate < 0.0 || discountRate > 1.0) {
            throw new InvalidDiscountRateException(
                "Хөнгөлөлтийн хувь 0.0-с 1.0-ийн хооронд байх ёстой. Одоогийн утга: " +
                    discountRate
            );
        }
        int afterCategory = super.calculate(discountRate);
        return (int) (afterCategory * (1 - EBOOK_EXTRA_DISCOUNT));
    }

    /**
     * Override 2: bulk хөнгөлөлт 3+ номоос (Book-д 5+).
     */
    @Override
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
        if (boughtCount >= BULK_THRESHOLD) {
            return (int) (currentPrice * 0.95);
        }
        return currentPrice;
    }

    /**
     * Override 3: 20 000T-с дээш бол -1 000T хасна (Book-д 30 000T / -2 000T).
     */
    @Override
    public int calculate(int currentPrice) {
        if (currentPrice < 0) {
            throw new InvalidPriceException(
                "Одоогийн үнэ сөрөг байж болохгүй. Одоогийн утга: " +
                    currentPrice
            );
        }
        if (getPrice() >= EXPENSIVE_THRESHOLD) {
            return currentPrice - EXPENSIVE_DEDUCTION;
        }
        return currentPrice;
    }

    @Override
    public String toString() {
        return String.format(
            "[EBook] %s | %dT | %s | %s | %.1fMB | %.1f★",
            getName(),
            getPrice(),
            getCategory().getName(),
            fileFormat,
            fileSizeMB,
            rating
        );
    }
}
