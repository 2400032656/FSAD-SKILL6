package com.klu;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1 Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 2 Total book count
    @GetMapping("/count")
    public int getCount() {
        return 100;
    }

    // 3 Book price
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }

    // 4 List of book titles
    @GetMapping("/books")
    public List<String> getBooks() {
        return Arrays.asList("Java", "Python", "Spring Boot", "Data Structures");
    }

    // 5 Book by ID
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book ID: " + id;
    }

    // 6 Search book
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book: " + title;
    }

    // 7 Author
    @GetMapping("/author/{name}")
    public String authorName(@PathVariable String name) {
        return "Books written by Author: " + name;
    }

    // 8 Add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book Added Successfully";
    }

    // 9 View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}