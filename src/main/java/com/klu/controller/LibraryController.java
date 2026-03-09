package com.klu.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.klu.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1 Welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library";
    }

    // 2 Total Books
    @GetMapping("/count")
    public int countBooks() {
        return 10;
    }

    // 3 Book Price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4 List of books
    @GetMapping("/books")
    public List<String> getBooks() {

        List<String> books = new ArrayList<>();
        books.add("Java");
        books.add("Spring Boot");
        books.add("Python");

        return books;
    }

    // 5 Book by ID
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book ID: " + id;
    }

    // 6 Search book
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching book: " + title;
    }

    // 7 Author name
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Author name: " + name;
    }

    // 8 Add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {

        bookList.add(book);
        return "Book Added Successfully";
    }

    // 9 View books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }

}