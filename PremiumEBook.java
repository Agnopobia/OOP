/**
 * Онцгой цахим ном — EBook-оос удамшина.
 *
 * EBook-оос нэмэлт ялгаа:
 *   - Бүх хөнгөлөлтийн дараа нэмэлт 5% (PREMIUM_EXTRA_DISCOUNT)
 *   - Татахад өвөрмөц сертификат код харуулна
 *   - Зохиогчийн гарын үсэгтэй тэмдэглэл (заавал биш)
 */
public class PremiumEBook extends EBook {

    public static final double PREMIUM_EXTRA_DISCOUNT = 0.05;

    // ── B. Өөрийн онцлог өгөгдөл ────────────────────────────────
    private final String authorNote;   // зохиогчийн гарын үсэгтэй тэмдэглэл
    private final String certificate;  // өвөрмөц татах сертификат

    // ── D. Байгуулагч 1 — бүгдийг тодорхойлно ──────────────────
    /**
     * super(...) — EBook-ийн байгуулагч 1-ийг дуудна.
     * @throws IllegalArgumentException  certificate хоосон бол
     */
    public PremiumEBook(String name, int price, Category category,
                        String fileFormat, String downloadUrl,
                        double fileSizeMB, double rating,
                        String authorNote, String certificate) {
        super(name, price, category, fileFormat, downloadUrl, fileSizeMB, rating);
        if (certificate == null || certificate.isBlank()) {
            throw new IllegalArgumentException("Сертификат хоосон байж болохгүй.");
        }
        this.authorNote  = (authorNote != null) ? authorNote : "";
        this.certificate = certificate;
    }

    // ── D. Байгуулагч 2 — зохиогчийн тэмдэглэлгүй ──────────────
    /** this(...) — байгуулагч 1-ийг authorNote="" гэж дуудна. */
    public PremiumEBook(String name, int price, Category category,
                        String fileFormat, String downloadUrl,
                        double fileSizeMB, double rating, String certificate) {
        this(name, price, category, fileFormat, downloadUrl,
             fileSizeMB, rating, "", certificate);
    }

    public String getAuthorNote()  { return authorNote; }
    public String getCertificate() { return certificate; }

    // ── C. Эцгийн үйлдлийг override хийх ───────────────────────

    /**
     * Override 1: EBook-ийн calculate(double)-г super-ээр дуудаж,
     * дээр нь нэмэлт 5% хасна.
     * super.calculate(discountRate) → EBook-ийн хувилбар
     *   (категори + цахим 10%) → дараа нь онцгой 5%.
     */
    @Override
    public int calculate(double discountRate) {
        int afterEBook = super.calculate(discountRate);
        return (int) (afterEBook * (1 - PREMIUM_EXTRA_DISCOUNT));
    }

    /**
     * Override 2: EBook-ийн татах үйлдэлд сертификат нэмж харуулна.
     * super.download() — EBook-ийн download()-г эхлээд дуудна.
     */
    @Override
    public void download() {
        super.download();
        System.out.println("  Сертификат : " + certificate);
        if (!authorNote.isBlank()) {
            System.out.println("  Тэмдэглэл  : " + authorNote);
        }
    }

    /** PremiumEBook-ийн бүрэн мэдээллийг хэвлэнэ. */
    public void printPremiumInfo(String currency) {
        printEBookInfo(currency);
        System.out.printf("    %-10s: %s%n", "Сертификат", certificate);
        if (!authorNote.isBlank()) {
            System.out.printf("    %-10s: %s%n", "Тэмдэглэл", authorNote);
        }
    }

    @Override
    public String toString() {
        return String.format("[PremiumEBook] %s | %dT | %s | CERT:%s",
            getName(), getPrice(), getCategory().getName(), certificate);
    }
}
