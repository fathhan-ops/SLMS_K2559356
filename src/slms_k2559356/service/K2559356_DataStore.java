/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package slms_k2559356.service;
import java.util.ArrayList;
import slms_k2559356.model.*;
/**
 *
 * @author User
 */
public class K2559356_DataStore {

    public final ArrayList<K2559356_Book> books = new ArrayList<>();
    public final ArrayList<K2559356_User> users = new ArrayList<>();
    public final ArrayList<K2559356_BorrowRecord> borrowRecords = new ArrayList<>();
    public final ArrayList<K2559356_Reservation> reservations = new ArrayList<>();
    public final ArrayList<K2559356_Notification> notifications = new ArrayList<>();

    private static K2559356_DataStore instance;

    private K2559356_DataStore() { seed(); }

    public static K2559356_DataStore get() {
        if (instance == null) instance = new K2559356_DataStore();
        return instance;
    }

    private void seed() {
        users.add(new K2559356_User("U001","Nimal","u001@mail.com","0771111111","Student"));
        users.add(new K2559356_User("U002","Kamal","u002@mail.com","0772222222","Faculty"));
        users.add(new K2559356_User("U003","Sena","u003@mail.com","0773333333","Guest"));

        books.add(new K2559356_Book("B001","Java Programming","Deitel","IT","978-000000001","Available","Featured Book"));
        books.add(new K2559356_Book("B002","Data Structures","Sahni","IT","978-000000002","Available",""));
        books.add(new K2559356_Book("B003","Software Engineering","Pressman","IT","978-000000003","Available","Recommended"));
        
       
users.add(new K2559356_User("admin", "Admin User", "admin@mail.com", "0000000000", "Faculty"));
users.add(new K2559356_User("stu1", "Student One", "stu1@mail.com", "0711111111", "Student"));
users.add(new K2559356_User("gst1", "Guest One", "gst1@mail.com", "0722222222", "Guest"));


      
    }


}
