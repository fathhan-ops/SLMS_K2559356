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
public class K2559356_Reservation {
   
    private String reservationId;
    private String userId;
    private String bookId;
    private String reservedOn;
    private String status; // Active / Cancelled / Fulfilled

    public K2559356_Reservation(String reservationId, String userId, String bookId, String reservedOn, String status) {
        this.reservationId = reservationId;
        this.userId = userId;
        this.bookId = bookId;
        this.reservedOn = reservedOn;
        this.status = status;
    }

    public String getReservationId() { return reservationId; }
    public String getUserId() { return userId; }
    public String getBookId() { return bookId; }
    public String getReservedOn() { return reservedOn; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }


}
