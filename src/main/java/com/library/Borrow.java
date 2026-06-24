package com.library;

import java.time.LocalDate;

public class Borrow {
    private final int id;
    private final Book book;
    private final String loanCode;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private boolean returned;

    public Borrow(int id, Book book, String loanCode, LocalDate borrowDate, LocalDate dueDate, boolean returned) {
        this.id = id;
        this.book = book;
        this.loanCode = loanCode;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returned = returned;
    }

    public int getId() { return id; }
    public Book getBook() { return book; }
    public String getLoanCode() { return loanCode; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }
}
