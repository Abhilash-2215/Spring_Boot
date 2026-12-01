package com.example.demo.Controller;

import com.example.demo.Book;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    @GetMapping
    public String getAllBooks() {
        return "Displaying all books";
    }

    @GetMapping("/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book ID: " + id;
    }

    @GetMapping("/search")
    public String searchByAuthor(@RequestParam String author) {
        return "Searching books by author: " + author;
    }

    @PostMapping
    public String addBook(@RequestBody Book book) {
        return "Book added successfully: " + book.getTitle();
    }

    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book book) {
        return "Book with ID " + id + " updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        return "Book with ID " + id + " deleted successfully";
    }
}