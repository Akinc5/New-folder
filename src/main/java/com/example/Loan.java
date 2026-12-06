package com.example;

import java.math.BigDecimal;
import java.sql.Date;

public class Loan {

    private int id;
    private int borrowerId;
    private int loanProductId;
    private BigDecimal principalAmount;
    private BigDecimal interestRate;
    private int loanTerm; // in months
    private Date disbursementDate;
    private String status;

    public Loan(int id, int borrowerId, int loanProductId, BigDecimal principalAmount, BigDecimal interestRate, int loanTerm, Date disbursementDate, String status) {
        this.id = id;
        this.borrowerId = borrowerId;
        this.loanProductId = loanProductId;
        this.principalAmount = principalAmount;
        this.interestRate = interestRate;
        this.loanTerm = loanTerm;
        this.disbursementDate = disbursementDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public void setBorrowerId(int borrowerId) {
        this.borrowerId = borrowerId;
    }

    public int getLoanProductId() {
        return loanProductId;
    }

    public void setLoanProductId(int loanProductId) {
        this.loanProductId = loanProductId;
    }

    public BigDecimal getPrincipalAmount() {
        return principalAmount;
    }

    public void setPrincipalAmount(BigDecimal principalAmount) {
        this.principalAmount = principalAmount;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public int getLoanTerm() {
        return loanTerm;
    }

    public void setLoanTerm(int loanTerm) {
        this.loanTerm = loanTerm;
    }

    public Date getDisbursementDate() {
        return disbursementDate;
    }

    public void setDisbursementDate(Date disbursementDate) {
        this.disbursementDate = disbursementDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        Borrower borrower = BorrowerDAO.getBorrowerById(borrowerId);
        return "Loan ID: " + id + " (" + borrower.getFirstName() + " " + borrower.getLastName() + ")";
    }
}