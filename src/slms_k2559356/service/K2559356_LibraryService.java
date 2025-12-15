/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package slms_k2559356.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import slms_k2559356.model.*;
/**
 *
 * @author User
 */
public class K2559356_LibraryService {
    
   public K2559356_User login(String userId, String password, String role) {

    // Default password for this CW (no DB)
    if (!password.equals("123")) {
        return null;
    }

    for (K2559356_User u : ds().users) {
        if (u.getUserId().equalsIgnoreCase(userId)
                && u.getMembershipType().equalsIgnoreCase(role)) {
            return u;
        }
    }
    return null;


}

  
    private final K2559356_DataStore ds = K2559356_DataStore.get();

    public K2559356_DataStore ds() { return ds; }

    private String nowTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
    }

    public String buildFeatures(boolean featured, boolean recommended, boolean special) {
        StringBuilder sb = new StringBuilder();
        if (featured) sb.append("Featured Book");
        if (recommended) { if (sb.length()>0) sb.append(", "); sb.append("Recommended"); }
        if (special) { if (sb.length()>0) sb.append(", "); sb.append("Special Edition"); }
        return sb.toString();
    }

    public K2559356_Book findBook(String bookId) {
        for (K2559356_Book b : ds.books) if (b.getBookId().equalsIgnoreCase(bookId)) return b;
        return null;
    }

    public K2559356_User findUser(String userId) {
        for (K2559356_User u : ds.users) if (u.getUserId().equalsIgnoreCase(userId)) return u;
        return null;
    }

    public void addBook(K2559356_Book b) {
        if (findBook(b.getBookId()) != null) throw new IllegalArgumentException("Book ID already exists.");
        ds.books.add(b);
    }

    public void updateBook(K2559356_Book updated) {
        K2559356_Book b = findBook(updated.getBookId());
        if (b == null) throw new IllegalArgumentException("Book not found.");
        b.setTitle(updated.getTitle());
        b.setAuthor(updated.getAuthor());
        b.setCategory(updated.getCategory());
        b.setIsbn(updated.getIsbn());
        b.setState(updated.getState());
        b.setFeatures(updated.getFeatures());
    }

    public void removeBook(String bookId) {
        K2559356_Book b = findBook(bookId);
        if (b == null) throw new IllegalArgumentException("Book not found.");
        ds.books.remove(b);
    }

    public void addUser(K2559356_User u) {
        if (findUser(u.getUserId()) != null) throw new IllegalArgumentException("User ID already exists.");
        ds.users.add(u);
    }

    public void updateUser(K2559356_User updated) {
        K2559356_User u = findUser(updated.getUserId());
        if (u == null) throw new IllegalArgumentException("User not found.");
        u.setName(updated.getName());
        u.setEmail(updated.getEmail());
        u.setContact(updated.getContact());
        u.setMembershipType(updated.getMembershipType());
    }

    public void removeUser(String userId) {
        K2559356_User u = findUser(userId);
        if (u == null) throw new IllegalArgumentException("User not found.");
        ds.users.remove(u);
    }

    public int activeBorrowCount(String userId) {
        int c = 0;
        for (K2559356_BorrowRecord r : ds.borrowRecords)
            if (!r.isReturned() && r.getUserId().equalsIgnoreCase(userId)) c++;
        return c;
    }

    public K2559356_BorrowRecord findActiveBorrow(String userId, String bookId) {
        for (K2559356_BorrowRecord r : ds.borrowRecords)
            if (!r.isReturned() && r.getUserId().equalsIgnoreCase(userId) && r.getBookId().equalsIgnoreCase(bookId))
                return r;
        return null;
    }

    public String computeDueDateText(String borrowDate, int dueDays) {
        return borrowDate + " (+ " + dueDays + " days)";
    }

    public double calculateFine(String membershipType, int overdueDays) {
        if (overdueDays <= 0) return 0;
        int rate;
        switch (membershipType) {
            case "Faculty": rate = 20; break;
            case "Guest": rate = 100; break;
            default: rate = 50; // Student
        }
        return rate * overdueDays;
    }

    public void borrowBook(String userId, String bookId, String borrowDate) {
        K2559356_User u = findUser(userId);
        K2559356_Book b = findBook(bookId);
        if (u == null || b == null) throw new IllegalArgumentException("Select a valid user and book.");
        if (!"Available".equalsIgnoreCase(b.getState())) throw new IllegalArgumentException("Book is not available.");
        if (activeBorrowCount(userId) >= u.getBorrowLimit())
            throw new IllegalArgumentException("Borrow limit reached for " + u.getMembershipType() + ".");

        String recordId = "R" + String.format("%03d", ds.borrowRecords.size() + 1);
        String dueDate = computeDueDateText(borrowDate, u.getDueDays());

        ds.borrowRecords.add(new K2559356_BorrowRecord(recordId, userId, bookId, borrowDate, dueDate));
        b.setState("Borrowed");

        ds.notifications.add(new K2559356_Notification(nowTime(), userId,
                "Borrowed " + b.getBookId() + " (" + b.getTitle() + "). Due: " + dueDate));
    }

    public double returnBook(String userId, String bookId, String returnDate, int overdueDays) {
        K2559356_User u = findUser(userId);
        K2559356_Book b = findBook(bookId);
        if (u == null || b == null) throw new IllegalArgumentException("Select a valid user and book.");

        K2559356_BorrowRecord r = findActiveBorrow(userId, bookId);
        if (r == null) throw new IllegalArgumentException("No active borrow record found for this user & book.");

        double fine = calculateFine(u.getMembershipType(), overdueDays);
        r.markReturned(returnDate, overdueDays, fine);
        b.setState("Available");

        ds.notifications.add(new K2559356_Notification(nowTime(), userId,
                "Returned " + b.getBookId() + " (" + b.getTitle() + "). Fine: LKR " + fine));

        // notify reservation
        for (K2559356_Reservation res : ds.reservations) {
            if (res.getBookId().equalsIgnoreCase(bookId) && "Active".equalsIgnoreCase(res.getStatus())) {
                ds.notifications.add(new K2559356_Notification(nowTime(), res.getUserId(),
                        "Reserved book is now available: " + b.getBookId() + " (" + b.getTitle() + ")"));
                res.setStatus("Fulfilled");
                b.setState("Reserved");
                break;
            }
        }

        return fine;
    }
 
    public void reserveBook(String userId, String bookId, String reservedOn) {
        K2559356_Book b = findBook(bookId);
        if (b == null) throw new IllegalArgumentException("Book not found.");
        String reservationId = "RS" + String.format("%03d", ds.reservations.size() + 1);
        ds.reservations.add(new K2559356_Reservation(reservationId, userId, bookId, reservedOn, "Active"));
        b.setState("Reserved");
        ds.notifications.add(new K2559356_Notification(nowTime(), userId,
                "Reserved " + b.getBookId() + " (" + b.getTitle() + ")."));
    }

    public void cancelReservation(String reservationId) {
        for (K2559356_Reservation r : ds.reservations) {
            if (r.getReservationId().equalsIgnoreCase(reservationId)) {
                r.setStatus("Cancelled");
                return;
            }
        }
        throw new IllegalArgumentException("Reservation not found.");
    }


}
