package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Fine {

    @Id
    private Long fineId;

    private Double amount;

    @OneToOne
    private Borrow borrow;

    public Fine() {
    }

    // Getters
    public Long getFineId() {
        return fineId;
    }

    public Double getAmount() {
        return amount;
    }

    public Borrow getBorrow() {
        return borrow;
    }

    // Setters
    public void setFineId(Long fineId) {
        this.fineId = fineId;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setBorrow(Borrow borrow) {
        this.borrow = borrow;
    }
}
