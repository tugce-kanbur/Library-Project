package model;


import enums.BookCategory;
import enums.BookStatus;
import util.IdGenerator;

import java.time.LocalDate;
import java.util.Objects;

public class Book {
    private final String bookId;
    private final Author author;
    private final String name;
    private double price;
    private BookStatus status;
    private final int edition;
    private LocalDate dateOfPurchase;
    private Reader owner;
    private BookCategory category;
    private int quantity=1;

    public Book(Author author, String name, int edition, double price, BookStatus status, Reader owner, LocalDate dateOfPurchase, int quantity,BookCategory category) {
        this.bookId = IdGenerator.generateBookId();
        this.author = author;
        this.name = name;
        this.edition = edition;
        this.price = price;
        this.status = status;
        this.owner = owner;
        this.dateOfPurchase = dateOfPurchase;
        this.quantity = quantity;
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public int getEdition() {
        return edition;
    }

    public LocalDate getDateOfPurchase() {
        return dateOfPurchase;
    }

    public void setDateOfPurchase(LocalDate dateOfPurchase) {
        this.dateOfPurchase = dateOfPurchase;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getBookId() {
        return bookId;
    }

    public Author getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public BookStatus getStatus() {
        return status;
    }

    public String getTitle() {
        return name;
    }
    public BookCategory getCategory() {
        return category;
    }

    public void setCategory(BookCategory category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }
    public Reader getOwner() {
        return owner;
    }

    public void setOwner(Reader owner) {
        this.owner = owner;
    }

    public void changeOwner(Reader newOwner){
        this.owner = newOwner;
        updateStatus(BookStatus.BORROWED);
    }

    public void updateStatus(BookStatus newStatus) {
        this.status = newStatus;
    }
    public void increaseQuantity() {
        this.quantity++;
    }


    public void decreaseQuantity() {
        if (quantity > 0) {
            this.quantity--;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(bookId, book.bookId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookId);
    }

    public void display(){
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + name);
        System.out.println("Author: " + author.getAuthorName());
        System.out.println("Edition: " + edition);
        System.out.println("Price: " + price + " TL");
        System.out.println("Status: " + status);
        System.out.println("Owner: " + (owner != null ? owner.getReaderName() : "Yok"));
        System.out.println("Kategori: " + category);
        System.out.println("Adet: " + quantity);
        System.out.println("Purchase Date: " + dateOfPurchase);
    }


}
