package com.library;

import static spark.Spark.*;

import com.google.gson.Gson;
import spark.ModelAndView;
import spark.template.velocity.VelocityTemplateEngine;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        staticFiles.location("/public");
        port(4567);

        LibraryService service = new LibraryService();
        Gson gson = new Gson();

        get("/", (req, res) -> {
            Map<String, Object> model = new HashMap<>();
            model.put("books", service.getBooks());
            model.put("clubs", service.getClubs());
            model.put("recommendations", service.getRecommendedBooks("Fantasy"));
            return render(model, "templates/home.vtl");
        });

        get("/books", (req, res) -> {
            Map<String, Object> model = new HashMap<>();
            model.put("books", service.getBooks());
            return render(model, "templates/books.vtl");
        });

        post("/borrow", (req, res) -> {
            String bookId = req.queryParams("bookId");
            service.borrowBook(Integer.parseInt(bookId));
            res.redirect("/books");
            return null;
        });

        get("/clubs", (req, res) -> {
            Map<String, Object> model = new HashMap<>();
            model.put("clubs", service.getClubs());
            return render(model, "templates/clubs.vtl");
        });

        get("/analytics", (req, res) -> {
            Map<String, Object> model = new HashMap<>();
            model.put("analytics", service.calculateAnalytics());
            return render(model, "templates/analytics.vtl");
        });

        get("/api/books", (req, res) -> {
            res.type("application/json");
            return gson.toJson(service.getBooks());
        });
    }

    private static String render(Map<String, Object> model, String templatePath) {
        model.put("layout", "templates/layout.vtl");
        return new VelocityTemplateEngine().render(new ModelAndView(model, templatePath));
    }
}
