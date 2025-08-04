package com.library.manager;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manages a collection of books in the library.
 * Provides functionality to add, remove, search, and display books.
 */
public class Library {
    private ArrayList<Book> books;

    /**
     * Creates a new Library with an empty collection of books.
     */
    public Library() {
        this.books = new ArrayList<>();
    }

    /**
     * Adds a book to the library.
     *
     * @param book the book to add
     * @return true if the book was added successfully, false if the book is null
     */
    public boolean addBook(Book book) {
        if (book == null) {
            return false;
        }
        books.add(book);
        return true;
    }

    /**
     * Removes a book from the library by its title.
     *
     * @param title the title of the book to remove
     * @return true if a book with the specified title was found and removed, false otherwise
     */
    public boolean removeBook(String title) {
        if (title == null || title.trim().isEmpty()) {
            return false;
        }
        
        return books.removeIf(book -> book.getTitle().equalsIgnoreCase(title.trim()));
    }

    /**
     * Searches for books by title containing the specified keyword (case-insensitive).
     *
     * @param keyword the keyword to search for in book titles
     * @return a list of books whose titles contain the keyword
     */
    public List<Book> searchByTitle(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String searchKeyword = keyword.trim().toLowerCase();
        return books.stream()
                   .filter(book -> book.getTitle().toLowerCase().contains(searchKeyword))
                   .collect(Collectors.toList());
    }

    /**
     * Gets all books in the library.
     *
     * @return a copy of the list of all books
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    /**
     * Displays all books in the library to the console.
     * If the library is empty, displays an appropriate message.
     */
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The library is empty. No books to display.");
            return;
        }
        
        System.out.println("\n=== Library Books ===");
        System.out.println("Total books: " + books.size());
        System.out.println("─".repeat(50));
        
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            System.out.printf("%d. Title: %s%n", i + 1, book.getTitle());
            System.out.printf("   Author: %s%n", book.getAuthor());
            System.out.printf("   Year: %d%n", book.getYear());
            System.out.println();
        }
    }

    /**
     * Gets the number of books in the library.
     *
     * @return the total number of books
     */
    public int getBookCount() {
        return books.size();
    }

    /**
     * Checks if the library is empty.
     *
     * @return true if the library has no books, false otherwise
     */
    public boolean isEmpty() {
        return books.isEmpty();
    }

    /**
     * Searches for books by author containing the specified keyword (case-insensitive).
     *
     * @param keyword the keyword to search for in author names
     * @return a list of books whose authors contain the keyword
     */
    public List<Book> searchByAuthor(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String searchKeyword = keyword.trim().toLowerCase();
        return books.stream()
                   .filter(book -> book.getAuthor().toLowerCase().contains(searchKeyword))
                   .collect(Collectors.toList());
    }

    /**
     * Searches for books published in a specific year.
     *
     * @param year the publication year to search for
     * @return a list of books published in the specified year
     */
    public List<Book> searchByYear(int year) {
        return books.stream()
                   .filter(book -> book.getYear() == year)
                   .collect(Collectors.toList());
    }
} 