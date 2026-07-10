package com.dgiakeimis.library_management_app;

public class Fine implements FeePolicy {

    // Counter used to generate a unique ID for each fine
    private static int fineCounter = 1;

    // Stores the unique identifier of the fine
    private int fineId;

    // Stores the loan associated with the fine
    private Loan loan;

    // Stores the calculated fine amount
    private double amount;

    // Stores the current payment status of the fine
    private String status;

    // Creates a new fine for an overdue loan and calculates the corresponding amount
    public Fine(Loan loan) {
        this.fineId = fineCounter++;
        this.loan = loan;
        int overdueDays = loan.getOverdueDays();
        this.amount = calculateFine(overdueDays);
        this.status = "Εκκρεμεί";
    }

    // Calculates the fine based on the number of overdue days
    // The charge is 1 euro per day with a maximum fine of 10 euros
    @Override
    public double calculateFine(int overdueDays) {
        return Math.min(overdueDays * 1.0, 10.0);
    }

    // Marks the fine as paid
    public void payFine() {
        this.status = "Πληρωμένο";
    }

    // Returns the unique identifier of the fine
    public int getFineId() {
        return fineId;
    }

    // Returns the loan associated with the fine
    public Loan getLoan() {
        return loan;
    }

    // Returns the calculated fine amount
    public double getAmount() {
        return amount;
    }

    // Returns the current payment status of the fine
    public String getStatus() {
        return status;
    }

    // Returns the full name of the student associated with the loan
    public String studentName() {
        return loan.getStudentName();
    }

    // Updates the payment status of the fine
    public void setStatus(String status) {
        this.status = status;
    }

    // Returns the loan associated with the fine
    public Loan setLoan() {
        return loan;
    }
}