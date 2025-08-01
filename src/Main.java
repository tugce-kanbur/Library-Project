import enums.BookCategory;
import enums.BookStatus;
import model.*;
import util.DateUtil;

import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Librarian admin = new Librarian("admin", "1234");
        Library library = new Library();
        /*Librarian librarian = new JuniorLibrarian("adim1", "5678");
        librarian.*/
        Map<String, MemberRecord> memberMap = new HashMap<>();
        Scanner input = new Scanner(System.in);

        System.out.println("Kütüphane Sistemine Hoş Geldiniz");

        System.out.print("Kullanıcı adınızı girin: ");
        String username = input.nextLine();
        System.out.print("Şifrenizi girin: ");
        String password = input.nextLine();

        if (!admin.getName().equals(username) || !admin.getPassword().equals(password)) {
            System.out.println("Giriş başarısız. Sistemden çıkılıyor...");
            return;
        }

        int choice;
        do {
            System.out.println("\nAna Menü:");
            System.out.println("1 - Kitap Ekle");
            System.out.println("2 - Kitapları Listele");
            System.out.println("3 - Kitap Sil");
            System.out.println("4 - Kitap Güncelle");
            System.out.println("5 - Yazara Göre Listele");
            System.out.println("6 - Kategoriye Göre Listele");
            System.out.println("7 - Üye Ekle");
            System.out.println("8 - Kitap Ödünç Ver");
            System.out.println("9 - Kitap İade Al");
            System.out.println("10 - Faturaları Göster");
            System.out.println("11 - Üye Bilgilerini Göster");
            System.out.println("12 - Çıkış");

            System.out.print("Seçiminiz: ");
            choice = Integer.parseInt(input.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Kitap adı: ");
                    String name = input.nextLine();
                    System.out.print("Yazar adı: ");
                    String authorName = input.nextLine();
                    System.out.print("Kategori (JOURNALS/STUDYBOOKS/MAGAZINES): ");
                    BookCategory category = BookCategory.valueOf(input.nextLine().toUpperCase());
                    System.out.print("Baskı sayısı: ");
                    int edition = Integer.parseInt(input.nextLine());
                    System.out.print("Fiyat: ");
                    double price = Double.parseDouble(input.nextLine());

                    Author author = new Author(authorName);
                    Book book = new Book(author, name, edition, price, BookStatus.AVAILABLE, null, LocalDate.now(), 1, category);
                    library.newBook(book);
                }
                case 2 -> library.showBook();
                case 3 -> {
                    System.out.print("Silinecek kitap ID: ");
                    String bookId = input.nextLine();
                    library.removeBookById(bookId);
                }
                case 4 -> {
                    System.out.print("Kitap ID: ");
                    String bookId = input.nextLine();
                    Book foundBook = null;
                    for (Book b : library.getBooks()) {
                        if (b.getBookId().equals(bookId)) {
                            foundBook = b;
                            break;
                        }
                    }
                    if (foundBook != null) {
                        System.out.print("Yeni fiyat: ");
                        double price = Double.parseDouble(input.nextLine());
                        foundBook.setPrice(price);
                        System.out.println("Kitap güncellendi.");
                    } else {
                        System.out.println("Kitap bulunamadı.");
                    }
                }
                case 5 -> {
                    System.out.print("Yazar adı: ");
                    String author = input.nextLine();
                    List<Book> found = admin.searchBook(library.getBooks(), author);
                    found.forEach(Book::display);
                }
                case 6 -> {
                    System.out.print("Kategori: ");
                    BookCategory category = BookCategory.valueOf(input.nextLine().toUpperCase());
                    library.getBooks().stream()
                            .filter(book -> book.getCategory() == category)
                            .forEach(Book::display);
                }
                case 7 -> {
                    System.out.print("Üye adı: ");
                    String name = input.nextLine();
                    Reader reader = new Reader(name);
                    MemberRecord member = new MemberRecord(reader);
                    memberMap.put(reader.getReaderId(), member);
                    library.newReader(reader);
                    System.out.println("Üye ID: " + reader.getReaderId());
                }
                case 8 -> {
                    System.out.print("Üye ID: ");
                    String memberId = input.nextLine();
                    MemberRecord member = memberMap.get(memberId);
                    if (member == null) {
                        System.out.println("Üye bulunamadı.");
                        break;
                    }
                    System.out.print("Kitap ID: ");
                    String bookId = input.nextLine();
                    Book book = null;
                    for (Book b : library.getBooks()) {
                        if (b.getBookId().equals(bookId)) {
                            book = b;
                            break;
                        }
                    }
                    if (book == null) {
                        System.out.println("Kitap bulunamadı.");
                        break;
                    }

                    if (admin.issueBook(book, member)) {
                        String invoice = admin.createBill(book, member, false, 0, library.invoiceMap);
                        System.out.println(invoice);
                    }
                }
                case 9 -> {
                    System.out.print("Üye ID: ");
                    String memberId = input.nextLine();
                    MemberRecord member = memberMap.get(memberId);
                    if (member == null) {
                        System.out.println("Üye bulunamadı.");
                        break;
                    }
                    System.out.print("Kitap ID: ");
                    String bookId = input.nextLine();
                    Book book = null;
                    for (Book b : library.getBooks()) {
                        if (b.getBookId().equals(bookId)) {
                            book = b;
                            break;
                        }
                    }
                    if (book == null) {
                        System.out.println("Kitap bulunamadı.");
                        break;
                    }

                    LocalDate returnDate = LocalDate.now();
                    int overdueDays = DateUtil.calculateDaysOverdue(book.getDateOfPurchase().plusDays(15), returnDate);

                    if (admin.returnBook(book, member)) {
                        String invoice = admin.createBill(book, member, true, overdueDays, library.invoiceMap);
                        System.out.println(invoice);
                    }
                }
                case 10 -> {
                    System.out.println("Tüm Faturalar:");
                    for (Map.Entry<String, String> entry : library.invoiceMap.entrySet()) {
                        System.out.println(entry.getKey() + ": " + entry.getValue());
                    }
                }
                case 11 -> {
                    System.out.print("Üye ID: ");
                    String memberId = input.nextLine();
                    MemberRecord member = memberMap.get(memberId);
                    if (member != null) {
                        System.out.println("Ad: " + member.getReader().getReaderName());
                        System.out.println("Toplam kitap: " + member.getReader().getBorrowedBooks().size());
                        System.out.println("Toplam ödeme: " + member.getReader().getTotalFeePaid());
                    } else {
                        System.out.println("Üye bulunamadı.");
                    }
                }
                case 12 -> System.out.println("Çıkış yapılıyor...");
                default -> System.out.println("Geçersiz seçim.");
            }
        } while (choice != 12);
    }
}
