package model;

import java.util.Date;

public class Transaction {
    private int transactionId;
    private int bookId;
    private String username;
    private Date issueDate;
    private Date returnDate;
    private double fine;

    public Transaction(int transactionId, int bookId, String username, Date issueDate, Date returnDate, double fine) {
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.username = username;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.fine = fine;
    }

    public int getTransactionId() { return transactionId; }
    public int getBookId() { return bookId; }
    public String getUsername() { return username; }
    public Date getIssueDate() { return issueDate; }
    public Date getReturnDate() { return returnDate; }
    public double getFine() { return fine; }
}