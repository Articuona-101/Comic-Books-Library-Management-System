package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.util.Date;

@Entity
public class Borrow {

    @Id
    private Long borrowId;

    @ManyToOne
    private Book book;

    @ManyToOne
    private Member member;

    private Date borrowDate;
    private Date returnDate;

    public Borrow() {
    }

    // Getters
    public Long getBorrowId() {
        return borrowId;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    // Setters
    public void setBorrowId(Long borrowId) {
        this.borrowId = borrowId;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }
}
