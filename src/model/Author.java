package model;

import Interfaces.Person;

import java.util.ArrayList;
import java.util.List;

public class Author implements Person {
    private String authorName;
    private final List<Book> writtenBooks;
    public Author(String authorName){
        this.authorName = authorName;
        this.writtenBooks = new ArrayList<>();
    }

    public String getAuthorName() {
        return authorName;
    }

    public List<Book> getWrittenBooks() {
        return writtenBooks;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public void newBook(Book book){
        if(!writtenBooks.contains(book)){
            writtenBooks.add(book);
        }
    }
    public void showBook(){
        System.out.println(authorName + " tarafından yazılan kitaplar:");
        for(Book book : writtenBooks){
            System.out.println("- " + book.getTitle());
        }
    }

    @Override
    public void whoYouAre() {
        System.out.println("Ben bir yazarım. Adım: " + authorName);
    }

}
