// ================================================================
//  EBook.java — Book классаас удамших жишээ
//
//  A. Эцгийн өгөгдөл (name, price, category) болон
//     бүх calculate() үйлдлүүдийг удамшин авч хэрэглэнэ.
//  B. Өөрийн онцлог өгөгдөл болон үйлдэл нэмсэн.
//  C. calculate(double) үйлдлийг super, this ашиглан сайжруулсан.
//  D. Байгуулагчийг олон хэлбэржилтээр тодорхойлсон.
//  E. Book классын calculate(char, int) үйлдлийг final болгосон
//     тул EBook дарж тодорхойлж чадахгүй.
// ================================================================
public class EBook extends Book {

    // ── B. Өөрийн онцлог өгөгдөл ────────────────────────────
    private String fileFormat;   // "PDF", "EPUB", "MOBI"
    private String downloadUrl;  // татах холбоос
    private double fileSizeMB;   // файлын хэмжээ

    // ── D. Байгуулагч — олон хэлбэржилт ─────────────────────

    /**
     * Байгуулагч 1: бүх талбарыг тодорхойлно.
     * super(...) — эцгийн Book байгуулагчийг дуудаж name, price, category тохируулна.
     */
    public EBook(String name, int price, Category category,
                 String fileFormat, String downloadUrl, double fileSizeMB) {
        super(name, price, category);        // A. эцгийн байгуулагчийг дуудав
        this.fileFormat  = fileFormat;
        this.downloadUrl = downloadUrl;
        this.fileSizeMB  = fileSizeMB;
    }

    /**
     * Байгуулагч 2: файлын хэмжээг өгөхгүй бол 5.0 MB гэж үзнэ.
     * this(...) — байгуулагч 1-ийг дуудаж давхардлаас зайлсхийнэ.
     */
    public EBook(String name, int price, Category category,
                 String fileFormat, String downloadUrl) {
        this(name, price, category, fileFormat, downloadUrl, 5.0);
    }

    /**
     * Байгуулагч 3: зөвхөн үндсэн мэдээлэл өгөхөд "PDF" болон
     * үндсэн URL автоматаар тохируулагдана.
     * this(...) — байгуулагч 2-ийг дуудна.
     */
    public EBook(String name, int price, Category category) {
        this(name, price, category, "PDF", "https://library.mn/download");
    }

    // ── A. Эцгийн үйлдлийг шууд ашигласан жишээ ─────────────
    // getName(), getPrice(), getCategory(), calculate(int),
    // calculate(int,int) гэх мэт бүх үйлдлүүд автоматаар
    // удамшсан тул дахин бичих шаардлагагүй.

    // ── B. Өөрийн онцлог үйлдэл ─────────────────────────────

    /** Файлын формат, хэмжээ, холбоосыг хэвлэнэ. */
    public void printFileInfo() {
        System.out.println("  Формат   : " + fileFormat);
        System.out.printf ("  Хэмжээ   : %.1f MB%n", fileSizeMB);
        System.out.println("  Холбоос  : " + downloadUrl);
    }

    /** Номыг татах үйлдлийг дуурайна. */
    public void download() {
        // this.getName() — энэ объектын эцгээс удамшсан getName()-ийг дуудна
        System.out.println("⬇ \"" + this.getName() + "\" татаж байна...");
        System.out.println("  URL: " + downloadUrl);
        System.out.println("  Дууслаа ✓");
    }

    public String getFileFormat()  { return fileFormat; }
    public String getDownloadUrl() { return downloadUrl; }
    public double getFileSizeMB()  { return fileSizeMB; }

    // ── C. Эцгийн үйлдлийг сайжруулж өөрчлөх ───────────────
    /**
     * Цахим номд хэвлэмэл номтой харьцуулахад нэмэлт 10%-ийн
     * хөнгөлөлт нэмж тооцно. (Хэвлэлтийн зардал байхгүй тул)
     *
     * super.calculate(discountRate) — эхлээд эцгийн тооцоог хийнэ
     *   (төрлийн хөнгөлөлтийг хасна).
     * Дараа нь EBook-ийн нэмэлт 10%-ийг бас хасна.
     */
    @Override
    public int calculate(double discountRate) {
        int priceAfterCategoryDiscount = super.calculate(discountRate);
        int ebookPrice = (int) (priceAfterCategoryDiscount * 0.90);
        System.out.printf(
            "    [цахим нэмэлт -10%%] %d -> %d%n",
            priceAfterCategoryDiscount, ebookPrice
        );
        return ebookPrice;
    }

    // ── E. final үйлдлийн талаар ─────────────────────────────
    // Book классад calculate(char, int) нь FINAL тул
    // доорх код бичвэл COMPILE АЛДАА гарна:
    //
    // @Override
    // public int calculate(char c, int price) { return 0; } // ← АЛДАА!

    /** Цахим номын мэдээллийг бүрэн хэвлэнэ. */
    public void printEBookInfo(String currency) {
        System.out.println("=== Цахим ном ===");
        // this.getName(), this.getPrice() — эцгээс удамшсан getterүүд
        System.out.println("  Нэр      : " + this.getName());
        System.out.println("  Үнэ      : " + this.getPrice() + currency);
        System.out.println("  Төрөл    : " + this.getCategory().getName());
        printFileInfo();
    }
}
