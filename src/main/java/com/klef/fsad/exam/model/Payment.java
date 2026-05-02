package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "payment_table")
public class Payment {

    @Id
    private Long paymentId;   // manually assigned

    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;
    private double amount;

    public Payment() {}

    public Payment(Long paymentId, String name, Date date, String status, double amount) {
        this.paymentId = paymentId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.amount = amount;
    }

    // Getters and Setters
    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}