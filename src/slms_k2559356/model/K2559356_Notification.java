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
public class K2559356_Notification {
  
    private String time;
    private String userId;
    private String message;
    private boolean read;

    public K2559356_Notification(String time, String userId, String message) {
        this.time = time;
        this.userId = userId;
        this.message = message;
        this.read = false;
    }

    public String getTime() { return time; }
    public String getUserId() { return userId; }
    public String getMessage() { return message; }
    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }


}
