package model;


import Interfaces.Person;
import enums.BookStatus;
import util.DateUtil;
import util.IdGenerator;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Librarian implements Person {
    String name;
    String password;
    public Librarian(String name, String password){
        this.name = name;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    @Override
    public void whoYouAre() {
        System.out.println("Görevli: " + name);
    }

    public List<Book> searchBook(List<Book> books, String keyword){
        return books.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(keyword.toLowerCase())
                        || book.getAuthor().getAuthorName().toLowerCase().contains(keyword.toLowerCase())
                        || String.valueOf(book.getEdition()).toLowerCase().contains(keyword.toLowerCase())).collect(Collectors.toList());
    }

    public boolean verifyMember(MemberRecord member){
        return member != null;
    }
    public boolean issueBook(Book book, MemberRecord member){
        if (book.getStatus() == BookStatus.AVAILABLE && member.getNoBooksIssued() < member.getMaxBookLimit()) {
            book.setStatus(BookStatus.BORROWED);
            book.setDateOfPurchase(DateUtil.getToday());
            book.changeOwner(member.getReader());
            member.incBooksIssued();
            member.payBill(book.getPrice());
            System.out.println(book.getTitle() + " kitabı " + member.getReader() + " adlı üyeye verildi.");
            return true;
        }
        System.out.println("Kitap verilemedi: Limit dolu veya kitap uygun değil.");
        return false;
    }
    public boolean returnBook(Book book, MemberRecord member){
        if (book.getStatus() == BookStatus.BORROWED) {
            book.setStatus(BookStatus.AVAILABLE);
            book.setOwner(null);
            member.decBooksIssued();
            member.payBill(-book.getPrice());
            System.out.println(member.getReader().getReaderName() + " kitabı iade etti: " + book.getTitle());
            return true;
        }
        System.out.println("Kitap zaten kütüphanede: " + book.getTitle());
        return false;
    }
    public double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        int overdueDays = DateUtil.calculateDaysOverdue(dueDate, returnDate);
        double finePerDay = 2.0;
        return overdueDays * finePerDay;
    }

    public String createBill(Book book, MemberRecord member, boolean isReturn, int overdueDays, Map<String, String> invoiceMap) {
        String invoiceId = IdGenerator.generateInvoiceId();
        double bookFee = isReturn ? -book.getPrice() : book.getPrice();
        double fine = overdueDays > 0 ? overdueDays * 2.0 : 0;
        double total = bookFee + fine;
        member.payBill(total);

        String bill = "FATURA ID: " + invoiceId +
                "\nÜye: " + member.getReader().getReaderName() +
                "\nKitap: " + book.getTitle() +
                "\nİşlem: " + (isReturn ? "İade" : "Ödünç Alma") +
                "\nKitap Ücreti: " + bookFee +
                "\nGecikme Cezası: " + fine +
                "\nToplam Ödeme: " + total + "₺";

        invoiceMap.put(invoiceId, bill);
        return bill;
    }
    }

