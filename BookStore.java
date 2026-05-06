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
                System.out.println(
                    displayNumber +
                        ". " +
                        book.getName() +
                        " - " +
                        book.getPrice() +
                        CURRENCY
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

        Book[] books = new Book[10];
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

                        // Step 1: category discount
                        double discountRate = chosenCategory.getDiscountRate();
                        int priceAfterStep = selectedBook.calculate(
                            discountRate
                        );
                        System.out.printf(
                            "    [1] Төрлийн хөнгөлөлт (-%d%%): %d%s -> %d%s%n",
                            (int) (discountRate * 100),
                            originalPrice,
                            CURRENCY,
                            priceAfterStep,
                            CURRENCY
                        );
                        int finalPrice = priceAfterStep;

                        // Step 2: bulk-buy discount (5+ books, extra 5%)
                        int before = finalPrice;
                        finalPrice = selectedBook.calculate(
                            finalPrice,
                            totalBooksBought
                        );
                        if (finalPrice < before) {
                            System.out.printf(
                                "    [2] Олон ном худалдан авсны хөнгөлөлт (-5%%, 5+ ном): %d%s -> %d%s%n",
                                before,
                                CURRENCY,
                                finalPrice,
                                CURRENCY
                            );
                        } else {
                            System.out.printf(
                                "    [2] Олон ном худалдан авсны хөнгөлөлт: хамаарахгүй (одоогоор %d ном)%n",
                                totalBooksBought
                            );
                        }

                        // Step 3: expensive book deduction (-2,000T if price >= 30,000T)
                        before = finalPrice;
                        finalPrice = selectedBook.calculate(finalPrice);
                        if (finalPrice < before) {
                            System.out.printf(
                                "    [3] Үнэтэй номын хөнгөлөлт (-2000%s, үнэ нь 30000%s-с дээш): %d%s -> %d%s%n",
                                CURRENCY,
                                CURRENCY,
                                before,
                                CURRENCY,
                                finalPrice,
                                CURRENCY
                            );
                        } else {
                            System.out.printf(
                                "    [3] Үнэтэй номын хөнгөлөлт: хамаарахгүй (үнэ нь %d%s < 30000%s)%n",
                                originalPrice,
                                CURRENCY,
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
