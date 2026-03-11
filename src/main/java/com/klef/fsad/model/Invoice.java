package com.klef.fsad.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
public class Invoice {

    @Id
    private Integer invoiceId;   // ID provided manually

    private String name;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date date;

    private String status;
    private double amount;

    public Invoice() {}

    public Integer getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Integer invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}