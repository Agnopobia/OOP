import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class BookStore {

    public static final String CURRENCY = "T";

    /**
     * Prints all books in the given category with display numbers.
     * @throws NullPointerException if books array or category is null
     */
    public static void showBooksByCategory(Book[] books, Category category) {
        if (books == null) {
            throw new NullPointerException(
                "Номуудын жагсаалт null байж болохгүй."
            );
        }
        if (category == null) {
            throw new NullPointerException("Төрөл null байж болохгүй.");
        }
        int displayNumber = 1;
        for (Book book : books) {
            if (book == null) continue;
            if (book.getCategory().getName().equals(category.getName())) {
                String badge = "";
                if (book instanceof PremiumEBook) badge = " [★ Онцгой цахим]";
                else if (book instanceof EBook) badge = " [Цахим]";
                System.out.println(
                    displayNumber +
                        ". " +
                        book.getName() +
                        " - " +
                        book.getPrice() +
                        CURRENCY +
                        badge
                );
                displayNumber++;
            }
        }
    }

    /**
     * Returns the book matching the given display number within a category.
     * @throws NullPointerException      if books array or category is null
     * @throws IllegalArgumentException  if displayNumber is less than 1
     */
    public static Book findBookByDisplayNumber(
        Book[] books,
        Category category,
        int displayNumber
    ) {
        if (books == null) {
            throw new NullPointerException(
                "Номуудын жагсаалт null байж болохгүй."
            );
        }
        if (category == null) {
            throw new NullPointerException("Төрөл null байж болохгүй.");
        }
        if (displayNumber < 1) {
            throw new IllegalArgumentException(
                "Дугаар 1-ээс багагүй байх ёстой. Одоогийн утга: " +
                    displayNumber
            );
        }
        int currentNumber = 1;
        for (Book book : books) {
            if (book == null) continue;
            if (book.getCategory().getName().equals(category.getName())) {
                if (currentNumber == displayNumber) {
                    return book;
                }
                currentNumber++;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<String, Category> categoryMap = new TreeMap<>();
        try {
            categoryMap.put("tuuh", new Category("tuuh", 0.10));
            categoryMap.put("surah bicig", new Category("surah bicig", 0.20));
            categoryMap.put("shuleg", new Category("shuleg", 0.15));
            categoryMap.put("duuri", new Category("duuri", 0.25));
        } catch (NullPointerException e) {
            System.out.println(
                "Төрлүүдийг эхлүүлэхэд алдаа гарлаа (null): " + e.getMessage()
            );
            sc.close();
            return;
        } catch (InvalidDiscountRateException e) {
            System.out.println(
                "Төрлүүдийг эхлүүлэхэд алдаа гарлаа (хөнгөлөлт буруу): " +
                    e.getMessage()
            );
            sc.close();
            return;
        } catch (IllegalArgumentException e) {
            System.out.println(
                "Төрлүүдийг эхлүүлэхэд алдаа гарлаа: " + e.getMessage()
            );
            sc.close();
            return;
        }

        Category[] categories = categoryMap.values().toArray(new Category[0]);

        Book[] books = new Book[25];
        try {
            books[0] = new Book(
                "Mongoliin tuuh",
                45_000,
                categoryMap.get("tuuh")
            );
            books[1] = new Book(
                "Delhiin tuuh",
                52_000,
                categoryMap.get("tuuh")
            );
            books[2] = new Book(
                "Nuuts Towchoo",
                38_000,
                categoryMap.get("tuuh")
            );
            books[3] = new Book(
                "Pizik 9",
                12_000,
                categoryMap.get("surah bicig")
            );
            books[4] = new Book(
                "Tsendiin shulegvvd",
                28_000,
                categoryMap.get("shuleg")
            );
            books[5] = new Book(
                "Bymbiin shulegvvd",
                32_000,
                categoryMap.get("shuleg")
            );
            books[6] = new Book(
                "English 9",
                6_000,
                categoryMap.get("surah bicig")
            );
            books[7] = new Book(
                "Biologi 9",
                10_000,
                categoryMap.get("surah bicig")
            );
            books[8] = new Book(
                "Urcirtai 3 tolgoi",
                25_000,
                categoryMap.get("duuri")
            );
            books[9] = new Book(
                "Romeo Juleta",
                29_000,
                categoryMap.get("duuri")
            );
            books[10] = new EBook(
                "Mongoliin Tuuh PDF",
                35_000,
                categoryMap.get("tuuh"),
                "PDF",
                "https://library.mn/dl/mongoliin-tuuh",
                8.5,
                4.7
            );
            books[11] = new EBook(
                "Digital Shuleg",
                22_000,
                categoryMap.get("shuleg"),
                "EPUB",
                "https://library.mn/dl/shuleg",
                3.2,
                4.2
            );
            books[12] = new PremiumEBook(
                "Nuuts Towchoo Premium",
                55_000,
                categoryMap.get("tuuh"),
                "MOBI",
                "https://vip.library.mn/dl/nuuts",
                15.0,
                4.9,
                "Ч.Баянмөнхийн гарын үсэгтэй",
                "CERT-2024-NTC-001"
            );

            // ── tuuh ──────────────────────────────────────────
            books[13] = new Book(
                "Chingis Haany Namtar",
                42_000,
                categoryMap.get("tuuh")
            );
            books[14] = new Book(
                "Mongolyn Ezent Guren",
                48_000,
                categoryMap.get("tuuh")
            );
            books[15] = new EBook(
                "Aziin Tuuh",
                30_000,
                categoryMap.get("tuuh"),
                "PDF",
                "https://library.mn/dl/aziin-tuuh",
                6.2,
                4.3
            );

            // ── surah bicig ───────────────────────────────────
            books[16] = new Book(
                "Matematik 9",
                8_000,
                categoryMap.get("surah bicig")
            );
            books[17] = new Book(
                "Mongol Hel 9",
                7_500,
                categoryMap.get("surah bicig")
            );
            books[18] = new Book(
                "Himi 9",
                9_500,
                categoryMap.get("surah bicig")
            );
            books[19] = new EBook(
                "Gazarzui 9",
                11_000,
                categoryMap.get("surah bicig"),
                "EPUB",
                "https://library.mn/dl/gazarzui",
                2.1,
                3.9
            );

            // ── shuleg ────────────────────────────────────────
            books[20] = new Book(
                "Natsagdorjiin Shulegvvd",
                18_000,
                categoryMap.get("shuleg")
            );
            books[21] = new Book(
                "Mongoliin Yaruunairag",
                22_000,
                categoryMap.get("shuleg")
            );
            books[22] = new PremiumEBook(
                "Orchin Ueiin Shuleg",
                35_000,
                categoryMap.get("shuleg"),
                "EPUB",
                "https://vip.library.mn/dl/orchin-shuleg",
                4.5,
                4.8,
                "Д.Нацагдоржийн гарын үсэгтэй",
                "CERT-2024-SHL-001"
            );

            // ── duuri ─────────────────────────────────────────
            books[23] = new Book(
                "Hun Chuluun Bolson Ni",
                26_000,
                categoryMap.get("duuri")
            );
            books[24] = new Book(
                "Jargaliin Zam",
                31_000,
                categoryMap.get("duuri")
            );
        } catch (NullPointerException e) {
            System.out.println(
                "Номуудыг эхлүүлэхэд алдаа гарлаа (null): " + e.getMessage()
            );
            sc.close();
            return;
        } catch (InvalidPriceException e) {
            System.out.println(
                "Номуудыг эхлүүлэхэд алдаа гарлаа (үнэ буруу): " +
                    e.getMessage()
            );
            sc.close();
            return;
        } catch (IllegalArgumentException e) {
            System.out.println(
                "Номуудыг эхлүүлэхэд алдаа гарлаа: " + e.getMessage()
            );
            sc.close();
            return;
        }

        Cart cart = new Cart();
        int totalToPay = 0;
        int totalOriginalPrice = 0;
        int totalBooksBought = 0;

        System.out.println("Номын дэлгүүр");

        while (true) {
            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i].getName());
            }
            System.out.print("Төрлөө сонгоно уу: ");

            if (!sc.hasNextInt()) {
                System.out.println("Буруу утга оруулсан байна.\n");
                sc.nextLine();
                continue;
            }

            int categoryNumber = sc.nextInt();
            sc.nextLine();

            if (categoryNumber < 1 || categoryNumber > categories.length) {
                System.out.println("Буруу сонголт!\n");
                continue;
            }

            Category chosenCategory = categories[categoryNumber - 1];
            System.out.println(chosenCategory.getName() + " номнууд:");

            try {
                showBooksByCategory(books, chosenCategory);
            } catch (NullPointerException e) {
                System.out.println(
                    "Номуудыг харуулахад алдаа гарлаа (null): " + e.getMessage()
                );
                continue;
            } catch (IllegalArgumentException e) {
                System.out.println(
                    "Номуудыг харуулахад алдаа гарлаа: " + e.getMessage()
                );
                continue;
            }

            System.out.print("Номын дугаарыг зайгаар тусгаарлана уу: ");
            String inputLine = sc.nextLine().trim();

            if (inputLine.isEmpty()) {
                System.out.println("Та ном сонгоогүй байна.\n");
            } else {
                String[] selectedNumbers = inputLine.split("\\s+");
                for (String text : selectedNumbers) {
                    try {
                        int num = Integer.parseInt(text);

                        Book selectedBook = findBookByDisplayNumber(
                            books,
                            chosenCategory,
                            num
                        );

                        if (selectedBook == null) {
                            System.out.println("Буруу дугаар: " + num);
                            continue;
                        }

                        totalBooksBought++;
                        totalOriginalPrice += selectedBook.getPrice();

                        int originalPrice = selectedBook.getPrice();
                        System.out.println(
                            "  " +
                                selectedBook.getName() +
                                " [" +
                                originalPrice +
                                CURRENCY +
                                "]"
                        );

                        // Step 1: category discount (+ EBook/PremiumEBook extra)
                        double discountRate = chosenCategory.getDiscountRate();
                        int priceAfterStep = selectedBook.calculate(
                            discountRate
                        );
                        if (selectedBook instanceof PremiumEBook) {
                            System.out.printf(
                                "    [1] Төрлийн хөнгөлөлт (-%d%%) + цахим -10%% + онцгой -5%%: %d%s -> %d%s%n",
                                (int) (discountRate * 100),
                                originalPrice,
                                CURRENCY,
                                priceAfterStep,
                                CURRENCY
                            );
                        } else if (selectedBook instanceof EBook) {
                            System.out.printf(
                                "    [1] Төрлийн хөнгөлөлт (-%d%%) + цахим нэмэлт -10%%: %d%s -> %d%s%n",
                                (int) (discountRate * 100),
                                originalPrice,
                                CURRENCY,
                                priceAfterStep,
                                CURRENCY
                            );
                        } else {
                            System.out.printf(
                                "    [1] Төрлийн хөнгөлөлт (-%d%%): %d%s -> %d%s%n",
                                (int) (discountRate * 100),
                                originalPrice,
                                CURRENCY,
                                priceAfterStep,
                                CURRENCY
                            );
                        }
                        int finalPrice = priceAfterStep;

                        // Step 2: bulk-buy discount (EBook: 3+, Book: 5+)
                        int bulkThreshold = (selectedBook instanceof EBook)
                            ? EBook.BULK_THRESHOLD
                            : 5;
                        int before = finalPrice;
                        finalPrice = selectedBook.calculate(
                            finalPrice,
                            totalBooksBought
                        );
                        if (finalPrice < before) {
                            System.out.printf(
                                "    [2] Олон ном худалдан авсны хөнгөлөлт (-5%%, %d+ ном): %d%s -> %d%s%n",
                                bulkThreshold,
                                before,
                                CURRENCY,
                                finalPrice,
                                CURRENCY
                            );
                        } else {
                            System.out.printf(
                                "    [2] Олон ном худалдан авсны хөнгөлөлт: хамаарахгүй (одоогоор %d ном, шаардлага %d+)%n",
                                totalBooksBought,
                                bulkThreshold
                            );
                        }

                        // Step 3: expensive deduction (EBook: -1000T@20000T, Book: -2000T@30000T)
                        int expThreshold = (selectedBook instanceof EBook)
                            ? EBook.EXPENSIVE_THRESHOLD
                            : 30_000;
                        int expDeduction = (selectedBook instanceof EBook)
                            ? EBook.EXPENSIVE_DEDUCTION
                            : 2_000;
                        before = finalPrice;
                        finalPrice = selectedBook.calculate(finalPrice);
                        if (finalPrice < before) {
                            System.out.printf(
                                "    [3] Үнэтэй номын хөнгөлөлт (-%d%s, үнэ нь %d%s-с дээш): %d%s -> %d%s%n",
                                expDeduction,
                                CURRENCY,
                                expThreshold,
                                CURRENCY,
                                before,
                                CURRENCY,
                                finalPrice,
                                CURRENCY
                            );
                        } else {
                            System.out.printf(
                                "    [3] Үнэтэй номын хөнгөлөлт: хамаарахгүй (үнэ нь %d%s < %d%s)%n",
                                originalPrice,
                                CURRENCY,
                                expThreshold,
                                CURRENCY
                            );
                        }

                        // Step 4: "tuuh" category extra 5%
                        before = finalPrice;
                        finalPrice = selectedBook.calculate("tuuh", finalPrice);
                        if (finalPrice < before) {
                            System.out.printf(
                                "    [4] 'Түүх' төрлийн нэмэлт хөнгөлөлт (-5%%): %d%s -> %d%s%n",
                                before,
                                CURRENCY,
                                finalPrice,
                                CURRENCY
                            );
                        } else {
                            System.out.printf(
                                "    [4] 'Түүх' төрлийн нэмэлт хөнгөлөлт: хамаарахгүй (төрөл нь '%s')%n",
                                selectedBook.getCategory().getName()
                            );
                        }

                        // Step 5: negative price guard
                        before = finalPrice;
                        finalPrice = selectedBook.calculate('n', finalPrice);
                        if (finalPrice != before) {
                            System.out.printf(
                                "    [5] Сөрөг үнийн хамгаалалт: үнэ %d%s байсныг 0%s болгон засав%n",
                                before,
                                CURRENCY,
                                CURRENCY
                            );
                        } else {
                            System.out.printf(
                                "    [5] Сөрөг үнийн хамгаалалт: шаардлагагүй (үнэ %d%s)%n",
                                finalPrice,
                                CURRENCY
                            );
                        }

                        // Step 6: every 3rd book is free
                        if (totalBooksBought % 3 == 0) {
                            finalPrice = selectedBook.calculate(
                                true,
                                finalPrice,
                                true
                            );
                            System.out.printf(
                                "    [6] Гурав дахь ном үнэгүй: %d%s -> 0%s%n",
                                before,
                                CURRENCY,
                                CURRENCY
                            );
                            System.out.println(
                                "  => " +
                                    selectedBook.getName() +
                                    " - 3 дахь ном үнэгүй!"
                            );
                        } else {
                            System.out.printf(
                                "    [6] Гурав дахь ном үнэгүй: хамаарахгүй (%d дугаар ном)%n",
                                totalBooksBought
                            );
                            System.out.println(
                                "  => " +
                                    selectedBook.getName() +
                                    " - " +
                                    finalPrice +
                                    CURRENCY
                            );
                        }

                        totalToPay += finalPrice;
                        cart.addBook(selectedBook);

                        // EBook бол татах сонголт харуулна
                        if (selectedBook instanceof PremiumEBook) {
                            System.out.println(
                                "  [★ Онцгой цахим ном — автоматаар татагдаж байна]"
                            );
                            ((PremiumEBook) selectedBook).download();
                        } else if (selectedBook instanceof EBook) {
                            EBook eb = (EBook) selectedBook;
                            eb.preview();
                            System.out.print("  Татах уу? (т=тийм): ");
                            String dlAnswer = sc.nextLine().trim();
                            if (
                                dlAnswer.equalsIgnoreCase("т") ||
                                dlAnswer.equalsIgnoreCase("t")
                            ) {
                                eb.download();
                            }
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Буруу формат: " + text);
                    } catch (NullPointerException e) {
                        System.out.println(
                            "Алдаа гарлаа (null утга): " + e.getMessage()
                        );
                    } catch (InvalidPriceException e) {
                        System.out.println(
                            "Алдаа гарлаа (үнийн алдаа): " + e.getMessage()
                        );
                    } catch (InvalidDiscountRateException e) {
                        System.out.println(
                            "Алдаа гарлаа (хөнгөлөлтийн алдаа): " +
                                e.getMessage()
                        );
                    } catch (IllegalArgumentException e) {
                        System.out.println("Алдаа гарлаа: " + e.getMessage());
                    }
                }
            }

            System.out.print("Дахин ном авах уу? (1=тийм, 2=үгүй): ");
            String proceed = sc.nextLine();
            if (proceed.equals("2")) break;
        }

        try {
            cart.printCart(CURRENCY);
        } catch (NullPointerException e) {
            System.out.println(
                "Тэрэг хэвлэхэд алдаа гарлаа (null): " + e.getMessage()
            );
        } catch (IllegalArgumentException e) {
            System.out.println(
                "Тэрэг хэвлэхэд алдаа гарлаа: " + e.getMessage()
            );
        }

        System.out.println("\nНийт: " + totalToPay + CURRENCY);
        sc.close();
    }
}
