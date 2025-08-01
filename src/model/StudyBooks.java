package model;

import enums.BookCategory;
import enums.BookStatus;

import java.time.LocalDate;

public class StudyBooks extends Book{
    private BookCategory bookCategory;

    public StudyBooks(Author author, String name, int edition, double price, BookStatus status, Reader owner, LocalDate dateOfPurchase, int quantity) {
        super(author, name, edition, price, status, owner, dateOfPurchase, quantity, BookCategory.STUDYBOOKS);
    }

    public BookCategory getBookCategory() {
        return bookCategory;
    }

    public void setBookCategory(BookCategory bookCategory) {
        this.bookCategory = bookCategory;
    }

    @Override
    public String getBookId() {
        return super.getBookId();
    }

    @Override
    public Author getAuthor() {
        return super.getAuthor();
    }

    @Override
    public double getPrice() {
        return super.getPrice();
    }

    @Override
    public BookStatus getStatus() {
        return super.getStatus();
    }

    @Override
    public String getTitle() {
        return super.getTitle();
    }

    @Override
    public int getQuantity() {
        return super.getQuantity();
    }

    @Override
    public Reader getOwner() {
        return super.getOwner();
    }

    @Override
    public void setOwner(Reader owner) {
        super.setOwner(owner);
    }

    @Override
    public void changeOwner(Reader newOrder) {
        super.changeOwner(newOrder);
    }

    @Override
    public void updateStatus(BookStatus newStatus) {
        super.updateStatus(newStatus);
    }

    @Override
    public void increaseQuantity() {
        super.increaseQuantity();
    }

    @Override
    public void decreaseQuantity() {
        super.decreaseQuantity();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public void display() {
        super.display();
    }
}
