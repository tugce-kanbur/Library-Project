package Interfaces;


import model.Book;

public interface Borrow {
    boolean borrowBook(Book book);
    boolean returnBook(Book book);
}
