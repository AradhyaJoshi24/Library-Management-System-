package com.library;

public class User {
    private final int id;
    private final String name;
    private final String favoriteGenre;
    private final String membershipType;

    public User(int id, String name, String favoriteGenre, String membershipType) {
        this.id = id;
        this.name = name;
        this.favoriteGenre = favoriteGenre;
        this.membershipType = membershipType;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getFavoriteGenre() { return favoriteGenre; }
    public String getMembershipType() { return membershipType; }
}
