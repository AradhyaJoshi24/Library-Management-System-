package com.library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

public class LibraryService {
    private final List<User> users = new ArrayList<>();
    private final List<Book> books = new ArrayList<>();
    private final List<Club> clubs = new ArrayList<>();
    private final List<Borrow> borrows = new ArrayList<>();

    public LibraryService() {
        seedData();
    }

    private void seedData() {
        users.add(new User(1, "Ava Patel", "Fantasy", "Explorer"));
        users.add(new User(2, "Rohan Singh", "Technology", "Researcher"));
        users.add(new User(3, "Mira Desai", "History", "Archivist"));

        books.add(new Book(1, "The Clockwork Library", "I. N. Author", "Fantasy", "A3", "New arrival", "A modern magic story with community quests.", true));
        books.add(new Book(2, "Code for Curiosity", "Anita Mehta", "Technology", "B1", "Good", "Bridge between practical code and digital library design.", true));
        books.add(new Book(3, "Streets of Memory", "Peter Narayan", "History", "C4", "Well maintained", "Community oral histories and archive lessons.", true));
        books.add(new Book(4, "Quiet Quests", "Sofia Rana", "Fantasy", "A2", "Like new", "A collaborative journey across book clubs and puzzles.", true));
        books.add(new Book(5, "Networked Stories", "Samir Yadav", "Technology", "B4", "Slightly worn", "A library-backed guide to digital communities.", true));

        clubs.add(new Club(1, "Fantasy Fellowship", "Fantasy", "Monthly story quests and world-building challenges.", 12));
        clubs.add(new Club(2, "Tech Talks", "Technology", "Hands-on sessions with library APIs and maker projects.", 8));
        clubs.add(new Club(3, "History Hive", "History", "Archive dives and local heritage storytelling.", 9));
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public List<Club> getClubs() {
        return Collections.unmodifiableList(clubs);
    }

    public List<Book> getRecommendedBooks(String genre) {
        return books.stream()
                .filter(Book::isAvailable)
                .filter(book -> book.getGenre().equalsIgnoreCase(genre))
                .limit(4)
                .collect(Collectors.toList());
    }

    public void borrowBook(int bookId) {
        books.stream().filter(book -> book.getId() == bookId).findFirst().ifPresent(book -> {
            if (book.isAvailable()) {
                book.setAvailable(false);
                String loanCode = generateLoanCode();
                borrows.add(new Borrow(borrows.size() + 1, book, loanCode, LocalDate.now(), LocalDate.now().plusDays(14), false));
            }
        });
    }

    public Map<String, Object> calculateAnalytics() {
        Map<String, Object> analytics = new HashMap<>();
        analytics.put("totalUsers", users.size());
        analytics.put("totalBooks", books.size());
        analytics.put("activeLoans", borrows.stream().filter(borrow -> !borrow.isReturned()).count());
        analytics.put("overdueLoans", borrows.stream().filter(borrow -> !borrow.isReturned() && borrow.getDueDate().isBefore(LocalDate.now())).count());
        analytics.put("topGenres", books.stream().collect(Collectors.groupingBy(Book::getGenre, Collectors.counting())));
        analytics.put("clubStats", clubs);
        return analytics;
    }

    private String generateLoanCode() {
        Random random = new Random();
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            code.append((char) ('A' + random.nextInt(26)));
        }
        return code.toString();
    }
}
