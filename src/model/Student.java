package model;

import Interfaces.Person;
import enums.MemberType;

import java.time.LocalDate;


public class Student extends MemberRecord implements Person {
    public Student(long memberId, Reader reader, String address, MemberType type, String phoneNo) {
        super(reader);
    }

    @Override
    public MemberRecord getMember() {
        return super.getMember();
    }

    @Override
    public long getMemberId() {
        return super.getMemberId();
    }

    @Override
    public void setMemberId(long memberId) {
        super.setMemberId(memberId);
    }

    @Override
    public void setDateOfMemberShip(LocalDate dateOfMemberShip) {
        super.setDateOfMemberShip(dateOfMemberShip);
    }

    @Override
    public LocalDate getDateOfMemberShip() {
        return super.getDateOfMemberShip();
    }

    @Override
    public int getMaxBookLimit() {
        return super.getMaxBookLimit();
    }

    @Override
    public void setMaxBookLimit(int maxBookLimit) {
        super.setMaxBookLimit(maxBookLimit);
    }

    @Override
    public int getNoBooksIssued() {
        return super.getNoBooksIssued();
    }

    @Override
    public void setNoBooksIssued(int noBooksIssued) {
        super.setNoBooksIssued(noBooksIssued);
    }

    @Override
    public Reader getReader() {
        return super.getReader();
    }

    @Override
    public void setReader(Reader reader) {
        super.setReader(reader);
    }

    @Override
    public String getAddress() {
        return super.getAddress();
    }

    @Override
    public void setAddress(String address) {
        super.setAddress(address);
    }

    @Override
    public double getTotalFee() {
        return super.getTotalFee();
    }

    @Override
    public void setTotalFee(double totalFee) {
        super.setTotalFee(totalFee);
    }

    @Override
    public String getPhoneNo() {
        return super.getPhoneNo();
    }

    @Override
    public void setPhoneNo(String phoneNo) {
        super.setPhoneNo(phoneNo);
    }

    @Override
    public MemberType getType() {
        return super.getType();
    }

    @Override
    public void setType(MemberType type) {
        super.setType(type);
    }

    @Override
    public void incBooksIssued() {
        super.incBooksIssued();
    }

    @Override
    public void decBooksIssued() {
        super.decBooksIssued();
    }

    @Override
    public void payBill(double amount) {
        super.payBill(amount);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public void whoYouAre() {
        System.out.println("Öğrenci üyesiyim: " + getReader().getReaderName());
    }
}
