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
public class K2559356_User {
 
    private String userId;
    private String name;
    private String email;
    private String contact;
    private String membershipType; // Student / Faculty / Guest

    public K2559356_User(String userId, String name, String email, String contact, String membershipType) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.contact = contact;
        this.membershipType = membershipType;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getContact() { return contact; }
    public String getMembershipType() { return membershipType; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setContact(String contact) { this.contact = contact; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }

    public int getBorrowLimit() {
        switch (membershipType) {
            case "Faculty": return 10;
            case "Guest": return 1;
            default: return 3; // Student
        }
    }

    public int getDueDays() {
        switch (membershipType) {
            case "Faculty": return 30;
            case "Guest": return 7;
            default: return 14; // Student
        }
    }

    @Override
    public String toString() {
        return userId + " - " + membershipType;
    }

  
}
