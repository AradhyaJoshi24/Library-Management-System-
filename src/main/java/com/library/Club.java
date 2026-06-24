package com.library;

public class Club {
    private final int id;
    private final String name;
    private final String genre;
    private final String description;
    private final int members;

    public Club(int id, String name, String genre, String description, int members) {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.description = description;
        this.members = members;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getGenre() { return genre; }
    public String getDescription() { return description; }
    public int getMembers() { return members; }
}
