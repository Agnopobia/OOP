public class EBookDemo {

    public static void main(String[] args) {

        Category tuuh = new Category("tuuh", 0.10);

        // ── D. Байгуулагч 3 (хамгийн энгийн) ───────────────
        EBook eb1 = new EBook("Монголын түүх", 45_000, tuuh);

        // ── D. Байгуулагч 2 (формат + URL өгсөн) ───────────
        EBook eb2 = new EBook("Дэлхийн түүх", 52_000, tuuh, "EPUB",
                              "https://library.mn/world-history");

        // ── D. Байгуулагч 1 (бүгдийг өгсөн) ────────────────
        EBook eb3 = new EBook("Нууц товчоо", 38_000, tuuh, "MOBI",
                              "https://library.mn/nuuts-towchoo", 12.5);

        System.out.println("======================================");
        System.out.println("   A. Эцгийн үйлдлийг шууд ашиглах");
        System.out.println("======================================");
        // getName(), getPrice(), getCategory() — Book-оос удамшсан
        System.out.println("Нэр    : " + eb1.getName());
        System.out.println("Үнэ    : " + eb1.getPrice() + "T");
        System.out.println("Төрөл  : " + eb1.getCategory().getName());
        // calculate(int) — Book-оос удамшсан, дарж бичээгүй
        System.out.println("30000T-с дээш тул -2000T : " + eb1.calculate(eb1.getPrice()) + "T");

        System.out.println("\n======================================");
        System.out.println("   B. Өөрийн онцлог үйлдэл");
        System.out.println("======================================");
        eb2.printEBookInfo("T");
        System.out.println();
        eb3.download();

        System.out.println("\n======================================");
        System.out.println("   C. Эцгийн calculate() сайжруулсан");
        System.out.println("======================================");
        System.out.println("-- Хэвлэмэл ном (Book) --");
        Book normalBook = new Book("Пизик 9", 12_000, new Category("surah bicig", 0.20));
        int normalFinal = normalBook.calculate(0.20);
        System.out.println("   Төрлийн хөнгөлөлтийн дараа: " + normalFinal + "T");

        System.out.println("-- Цахим ном (EBook) — нэмэлт 10% --");
        int ebookFinal = eb1.calculate(0.10);  // super + EBook-ийн 10%
        System.out.println("   Эцсийн үнэ: " + ebookFinal + "T");

        System.out.println("\n======================================");
        System.out.println("   D. Байгуулагч олон хэлбэржилт");
        System.out.println("======================================");
        System.out.println("Байгуулагч 3 (энгийн)  : " + eb1.getName()
                + " | " + eb1.getFileFormat() + " | " + eb1.getFileSizeMB() + "MB");
        System.out.println("Байгуулагч 2 (формат)  : " + eb2.getName()
                + " | " + eb2.getFileFormat() + " | " + eb2.getFileSizeMB() + "MB");
        System.out.println("Байгуулагч 1 (бүгд)    : " + eb3.getName()
                + " | " + eb3.getFileFormat() + " | " + eb3.getFileSizeMB() + "MB");

        System.out.println("\n======================================");
        System.out.println("   E. final үйлдэл — дарж болохгүй");
        System.out.println("======================================");
        // calculate(char, int) нь Book-д final тул
        // EBook дарж бичиж чадахгүй — гэхдээ хэрэглэж чадна:
        int guarded = eb1.calculate('n', -500);
        System.out.println("Сөрөг үнэ (-500) хамгаалагдсан үр дүн: " + guarded + "T");
        System.out.println("(final учраас EBook энэ дүрмийг өөрчлөх боломжгүй)");
    }
}
