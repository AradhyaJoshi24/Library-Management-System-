package com.library;

public class Book {
    private final int id;
    private final String title;
    private final String author;
    private final String genre;
    private final String shelfLocation;
    private final String conditionNotes;
    private final String description;
    private boolean available;

    public Book(int id, String title, String author, String genre, String shelfLocation, String conditionNotes, String description, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.shelfLocation = shelfLocation;
        this.conditionNotes = conditionNotes;
        this.description = description;
        this.available = available;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public String getShelfLocation() { return shelfLocation; }
    public String getConditionNotes() { return conditionNotes; }
    public String getDescription() { return description; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
