/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package slms_k2559356.model;

/**
 *
 * @author User
 */
public class K2559356_BorrowRecord {

    private String recordId;
    private String userId;
    private String bookId;
    private String borrowDate;
    private String dueDate;
    private String returnDate; // empty if not returned
    private int overdueDays;
    private double fine;

    public K2559356_BorrowRecord(String recordId, String userId, String bookId,
                                 String borrowDate, String dueDate) {
        this.recordId = recordId;
        this.userId = userId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = "";
        this.overdueDays = 0;
        this.fine = 0;
    }

    public String getRecordId() { return recordId; }
    public String getUserId() { return userId; }
    public String getBookId() { return bookId; }
    public String getBorrowDate() { return borrowDate; }
    public String getDueDate() { return dueDate; }
    public String getReturnDate() { return returnDate; }
    public int getOverdueDays() { return overdueDays; }
    public double getFine() { return fine; }

    public boolean isReturned() { return returnDate != null && !returnDate.isEmpty(); }

    public void markReturned(String returnDate, int overdueDays, double fine) {
        this.returnDate = returnDate;
        this.overdueDays = overdueDays;
        this.fine = fine;
    }

  
}
