import java.util.ArrayList;
import java.util.List;

/**
 * Represents a shopping cart holding a list of books.
 */
public class Cart {

    private List<Book> books;

    public Cart() {
        books = new ArrayList<>();
    }

    /**
     * Adds a Book to the cart.
     * @param book the Book to add
     * @throws NullPointerException if book is null
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new NullPointerException(
                "Тэргэнд нэмэх ном null байж болохгүй."
            );
        }
        books.add(book);
    }

    /**
     * Retrieves the Book at the given index (0-based).
     * @return the Book, or null if index is out of range
     * @throws IndexOutOfBoundsException if index is negative
     */
    public Book getBook(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException(
                "Индекс сөрөг байж болохгүй. Одоогийн утга: " + index
            );
        }
        if (index >= books.size()) {
            return null;
        }
        return books.get(index);
    }

    /**
     * Finds the first Book whose name matches.
     * @return matching Book, or null if not found
     * @throws NullPointerException     if name is null
     * @throws IllegalArgumentException if name is blank
     */
    public Book findBookByName(String name) {
        if (name == null) {
            throw new NullPointerException(
                "Хайх номын нэр null байж болохгүй."
            );
        }
        if (name.isBlank()) {
            throw new IllegalArgumentException(
                "Хайх номын нэр хоосон байж болохгүй."
            );
        }
        for (Book b : books) {
            if (b.getName().equals(name)) {
                return b;
            }
        }
        return null;
    }

    public int getCount() {
        return books.size();
    }

    public List<Book> getAllBooks() {
        return books;
    }

    /**
     * Prints a numbered list of everything currently in the cart.
     * @throws NullPointerException     if currency is null
     * @throws IllegalArgumentException if currency is blank
     */
    public void printCart(String currency) {
        if (currency == null) {
            throw new NullPointerException(
                "Валютын тэмдэгт null байж болохгүй."
            );
        }
        if (currency.isBlank()) {
            throw new IllegalArgumentException(
                "Валютын тэмдэгт хоосон байж болохгүй."
            );
        }
        if (books.isEmpty()) {
            System.out.println("Тэрэг хоосон байна.");
            return;
        }
        System.out.println("\n--- Таны тэрэг ---");
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            String badge = "";
            if (b instanceof PremiumEBook) {
                badge =
                    "  [Онцгой цахим | CERT:" +
                    ((PremiumEBook) b).getCertificate() +
                    "]";
            } else if (b instanceof EBook) {
                badge =
                    "  [Цахим | " +
                    ((EBook) b).getFileFormat() +
                    " | " +
                    String.format("%.1f", ((EBook) b).getFileSizeMB()) +
                    "MB]";
            }
            System.out.printf(
                "%d. %-30s %d%s%s%n",
                i + 1,
                b.getName(),
                b.getPrice(),
                currency,
                badge
            );
        }
    }
}
