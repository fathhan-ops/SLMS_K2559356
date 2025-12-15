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
public class K2559356_Book {
    
  
    private String bookId;
    private String title;
    private String author;
    private String category;
    private String isbn;
    private String state;     // Available / Borrowed / Reserved
    private String features;  // Featured, Recommended, Special Edition

    public K2559356_Book(String bookId, String title, String author, String category,
                         String isbn, String state, String features) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.state = state;
        this.features = features;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public String getIsbn() { return isbn; }
    public String getState() { return state; }
    public String getFeatures() { return features; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(String category) { this.category = category; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setState(String state) { this.state = state; }
    public void setFeatures(String features) { this.features = features; }

    @Override
    public String toString() {
        return bookId + " - " + title;
    }


}
