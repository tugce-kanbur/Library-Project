package model;

import enums.BookStatus;
import util.IdGenerator;

import java.util.*;


public class Library {
    private Set<Reader> readers;
    private List<Book> books;
    public Map<String, String> invoiceMap = new HashMap<>();

    public Library() {
        this.readers = new HashSet<>();
        this.books = new ArrayList<>();
        this.invoiceMap = new HashMap<>();
    }

    public Library(Set<Reader> readers) {
        this.readers = new HashSet<>(readers);
    }

    public Library(List<Book> books) {
        this.books = new ArrayList<>(books);
    }

    public Library(Map<String, String> invoiceMap) {
        this.invoiceMap = new HashMap<>(invoiceMap);
    }

    public void newBook(Book newBook){
        for (Book book : books) {
            if (book.equals(newBook)) {
                book.increaseQuantity();
                System.out.println("Kitap zaten mevcut, miktarı artırıldı: " + book.getTitle() + " (Yeni Adet: " + book.getQuantity() + ")");
                return;
            }
        }
        books.add(newBook);
        System.out.println("Yeni kitap eklendi: " + newBook.getTitle());
    }

    public void newReader(Reader reader){
        readers.add(reader);
        System.out.println("Yeni okuyucu eklendi: " + reader.getReaderName());
    }

    public Set<Reader> getReaders() {
        return Collections.unmodifiableSet(readers);
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public boolean lendBook(String bookId, Reader reader) {
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                boolean success = reader.borrowBook(book);
                if (success) {
                    book.updateStatus(BookStatus.BORROWED);
                    String invoiceId = IdGenerator.generateInvoiceId();
                    String detail = "Kitap ödünç alındı: " + book.getTitle() + ", Okuyucu: " + reader.getReaderName();
                    invoiceMap.put(invoiceId, detail);
                    System.out.println("Fatura oluşturuldu: " + invoiceId);
                } else {
                    System.out.println("Kitap zaten ödünç alınmış: " + book.getTitle());
                }
                return success;
            }
        }
        System.out.println("Kitap bulunamadı.");
        return false;
    }
    public boolean takeBackBook(String bookId, Reader reader) {
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                boolean returned = reader.returnBook(book);
                if (returned) {
                    book.updateStatus(BookStatus.AVAILABLE);
                    String invoiceId = IdGenerator.generateInvoiceId();
                    String detail = "Kitap iade edildi: " + book.getTitle() + ", Okuyucu: " + reader.getReaderName();
                    invoiceMap.put(invoiceId, detail);
                    System.out.println("Fatura oluşturuldu: " + invoiceId);
                } else {
                    System.out.println("Bu kitap kullanıcıda ödünç olarak görünmüyor.");
                }
                return returned;
            }
        }
        System.out.println("Kitap bulunamadı: " + bookId);
        return false;
    }

    public void showBook(){
        System.out.println("Kitaplar: ");
        for(Book book : books){
            book.display();
        }
    }

    public boolean removeBookById(String bookId) {
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getBookId().equals(bookId)) {
                if (book.getStatus() != null && book.getStatus().toString().equals("BORROWED")) {
                    System.out.println("Kitap ödünç alındığı için silinemez: " + book.getTitle());
                    return false;
                }
                iterator.remove();
                System.out.println("Kitap başarıyla silindi: " + book.getTitle());
                return true;
            }
        }
        System.out.println("Silinecek kitap bulunamadı: " + bookId);
        return false;
    }
    public void showAllInvoices() {
        if (invoiceMap.isEmpty()) {
            System.out.println("Henüz fatura oluşturulmadı.");
            return;
        }
        System.out.println("Tüm Faturalar:");
        for (Map.Entry<String, String> entry : invoiceMap.entrySet()) {
            System.out.println("Fatura ID: " + entry.getKey() + " -> " + entry.getValue());
        }
    }
    public void showInvoiceById(String invoiceId) {
        String invoice = invoiceMap.get(invoiceId);
        if (invoice != null) {
            System.out.println("Fatura Detayı: " + invoice);
        } else {
            System.out.println("Fatura bulunamadı: " + invoiceId);
        }
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Library library = (Library) o;
        return Objects.equals(readers, library.readers) && Objects.equals(books, library.books);
    }

    @Override
    public int hashCode() {
        return Objects.hash(readers, books);
    }
}
