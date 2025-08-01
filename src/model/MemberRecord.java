package model;

import enums.MemberType;

import java.time.LocalDate;

public class MemberRecord {
    private long memberId;
    private LocalDate dateOfMemberShip;
    private int maxBookLimit;
    private int noBooksIssued;
    private Reader reader;
    private String address;
    private double totalFee;
    private String phoneNo;
    private MemberType type;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    public MemberRecord(Reader reader){
        this.memberId = memberId;
        this.reader = reader;
        this.type = type;
        this.phoneNo = phoneNo;
        this.address = address;
        this.dateOfMemberShip = LocalDate.now();
        this.maxBookLimit = Reader.MAX_BOOK_LIMIT;
        this.noBooksIssued = 0;
        this.totalFee = 0.0;
    }

    public MemberRecord getMember(){
        return this;
    }

    public long getMemberId() {
        return memberId;
    }

    public void setMemberId(long memberId) {
        this.memberId = memberId;
    }

    public LocalDate getDateOfMemberShip() {
        return dateOfMemberShip;
    }

    public void setDateOfMemberShip(LocalDate dateOfMemberShip) {
        this.dateOfMemberShip = dateOfMemberShip;
    }

    public int getMaxBookLimit() {
        return maxBookLimit;
    }

    public void setMaxBookLimit(int maxBookLimit) {
        this.maxBookLimit = maxBookLimit;
    }

    public int getNoBooksIssued() {
        return noBooksIssued;
    }

    public void setNoBooksIssued(int noBooksIssued) {
        this.noBooksIssued = noBooksIssued;
    }

    public Reader getReader() {
        return reader;
    }

    public void setReader(Reader reader) {
        this.reader = reader;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(double totalFee) {
        this.totalFee = totalFee;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public MemberType getType() {
        return type;
    }

    public void setType(MemberType type) {
        this.type = type;
    }

    public void incBooksIssued(){
        if(noBooksIssued < maxBookLimit){
            noBooksIssued++;
        }else{
            System.out.println("Maksimum kitap limitine ulaşıldı");
        }
    }
    public void decBooksIssued(){
        if(noBooksIssued > 0){
            noBooksIssued--;
        }
    }

    public void payBill(double amount){
        this.totalFee += amount;
        if(amount > 0){
            System.out.println(reader.getReaderName() + " adlı kullanıcıdan ücret alındı: " + amount);
        }else if(amount < 0) {
            System.out.println(reader.getReaderName() + " adlı kullanıcıya iade yapıldı: " + (-amount));
        }
    }
}
