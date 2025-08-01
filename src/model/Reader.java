package model;

import Interfaces.Borrow;
import Interfaces.Person;
import enums.BookStatus;
import util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Reader implements Person, Borrow {
    private final String readerId;
    private List<Book> borrowedBooks;
    private double totalFeePaid;
    private String readerName;

    public static final int MAX_BOOK_LIMIT = 5;

    public Reader(String readerName){
        this.readerName = readerName;
        this.readerId = IdGenerator.generateReaderId();
        this.borrowedBooks = new ArrayList<>();
        this.totalFeePaid = 0;
    }
    public  boolean canBorrow(){
        return borrowedBooks.size() < MAX_BOOK_LIMIT;
    }

    public List<Book> getBorrowedBooks(){
        return new ArrayList<>(borrowedBooks);
    }

    public String getReaderId() {
        return readerId;
    }

    public double getTotalFeePaid() {
        return totalFeePaid;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public void setTotalFeePaid(double totalFeePaid) {
        this.totalFeePaid = totalFeePaid;
    }

    public String getReaderName() {
        return readerName;
    }

    public void setReaderName(String readerName) {
        this.readerName = readerName;
    }
    @Override
    public boolean borrowBook(Book book){
        if(!canBorrow()){
            System.out.println("Kitap limiti aşıldı.");
            return false;
        }
        if(book.getStatus() != BookStatus.AVAILABLE){
            System.out.println("Kitap uygun değil: " + book.getTitle());
            return false;
        }
        borrowedBooks.add(book);
        totalFeePaid += book.getPrice();
        book.updateStatus(BookStatus.BORROWED);
        book.changeOwner(this);
        return true;
    }
    @Override
    public boolean returnBook(Book book){
        if(!borrowedBooks.contains(book)){
            System.out.println("Bu kitap sizde değil: " + book.getTitle());
            return false;
        }
        borrowedBooks.remove(book);
        totalFeePaid -= book.getPrice();
        book.updateStatus(BookStatus.AVAILABLE);
        book.setOwner(null);
        return true;
    }
    @Override
    public void whoYouAre() {
        System.out.println("Üye ismi: " + readerName);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reader reader = (Reader) o;
        return this.getReaderId().equals(reader.getReaderId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(readerId);
    }

}
