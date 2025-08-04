package com.library.manager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Unit tests for the Library class.
 * Tests all major functionality including adding, removing, searching books.
 */
class LibraryTest {
    
    private Library library;
    private Book book1;
    private Book book2;
    private Book book3;

    @BeforeEach
    void setUp() {
        library = new Library();
        book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925);
        book2 = new Book("To Kill a Mockingbird", "Harper Lee", 1960);
        book3 = new Book("1984", "George Orwell", 1949);
    }

    @Test
    @DisplayName("New library should be empty")
    void testNewLibraryIsEmpty() {
        assertTrue(library.isEmpty());
        assertEquals(0, library.getBookCount());
    }

    @Test
    @DisplayName("Add book should work correctly")
    void testAddBook() {
        assertTrue(library.addBook(book1));
        assertFalse(library.isEmpty());
        assertEquals(1, library.getBookCount());
        
        List<Book> allBooks = library.getAllBooks();
        assertEquals(1, allBooks.size());
        assertEquals(book1, allBooks.get(0));
    }

    @Test
    @DisplayName("Add null book should return false")
    void testAddNullBook() {
        assertFalse(library.addBook(null));
        assertTrue(library.isEmpty());
        assertEquals(0, library.getBookCount());
    }

    @Test
    @DisplayName("Add multiple books should work correctly")
    void testAddMultipleBooks() {
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        
        assertEquals(3, library.getBookCount());
        assertFalse(library.isEmpty());
        
        List<Book> allBooks = library.getAllBooks();
        assertTrue(allBooks.contains(book1));
        assertTrue(allBooks.contains(book2));
        assertTrue(allBooks.contains(book3));
    }

    @Test
    @DisplayName("Remove book by title should work correctly")
    void testRemoveBook() {
        library.addBook(book1);
        library.addBook(book2);
        
        assertTrue(library.removeBook("The Great Gatsby"));
        assertEquals(1, library.getBookCount());
        
        List<Book> allBooks = library.getAllBooks();
        assertFalse(allBooks.contains(book1));
        assertTrue(allBooks.contains(book2));
    }

    @Test
    @DisplayName("Remove non-existent book should return false")
    void testRemoveNonExistentBook() {
        library.addBook(book1);
        
        assertFalse(library.removeBook("Non-existent Book"));
        assertEquals(1, library.getBookCount());
    }

    @Test
    @DisplayName("Remove book with null/empty title should return false")
    void testRemoveBookWithInvalidTitle() {
        library.addBook(book1);
        
        assertFalse(library.removeBook(null));
        assertFalse(library.removeBook(""));
        assertFalse(library.removeBook("   "));
        assertEquals(1, library.getBookCount());
    }

    @Test
    @DisplayName("Remove book should be case insensitive")
    void testRemoveBookCaseInsensitive() {
        library.addBook(book1);
        
        assertTrue(library.removeBook("the great gatsby"));
        assertEquals(0, library.getBookCount());
    }

    @Test
    @DisplayName("Search by title should work correctly")
    void testSearchByTitle() {
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        
        List<Book> results = library.searchByTitle("Great");
        assertEquals(1, results.size());
        assertEquals(book1, results.get(0));
        
        results = library.searchByTitle("kill");
        assertEquals(1, results.size());
        assertEquals(book2, results.get(0));
    }

    @Test
    @DisplayName("Search by title should be case insensitive")
    void testSearchByTitleCaseInsensitive() {
        library.addBook(book1);
        
        List<Book> results = library.searchByTitle("GREAT");
        assertEquals(1, results.size());
        assertEquals(book1, results.get(0));
        
        results = library.searchByTitle("gatsby");
        assertEquals(1, results.size());
        assertEquals(book1, results.get(0));
    }

    @Test
    @DisplayName("Search by title with empty/null keyword should return empty list")
    void testSearchByTitleWithInvalidKeyword() {
        library.addBook(book1);
        
        List<Book> results = library.searchByTitle(null);
        assertTrue(results.isEmpty());
        
        results = library.searchByTitle("");
        assertTrue(results.isEmpty());
        
        results = library.searchByTitle("   ");
        assertTrue(results.isEmpty());
    }

    @Test
    @DisplayName("Search by author should work correctly")
    void testSearchByAuthor() {
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        
        List<Book> results = library.searchByAuthor("Fitzgerald");
        assertEquals(1, results.size());
        assertEquals(book1, results.get(0));
        
        results = library.searchByAuthor("Lee");
        assertEquals(1, results.size());
        assertEquals(book2, results.get(0));
    }

    @Test
    @DisplayName("Search by author should be case insensitive")
    void testSearchByAuthorCaseInsensitive() {
        library.addBook(book1);
        
        List<Book> results = library.searchByAuthor("fitzgerald");
        assertEquals(1, results.size());
        assertEquals(book1, results.get(0));
    }

    @Test
    @DisplayName("Search by year should work correctly")
    void testSearchByYear() {
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        
        List<Book> results = library.searchByYear(1925);
        assertEquals(1, results.size());
        assertEquals(book1, results.get(0));
        
        results = library.searchByYear(2000);
        assertTrue(results.isEmpty());
    }

    @Test
    @DisplayName("Search should return multiple results when applicable")
    void testSearchMultipleResults() {
        Book book4 = new Book("Animal Farm", "George Orwell", 1945);
        library.addBook(book3); // 1984 by George Orwell
        library.addBook(book4); // Animal Farm by George Orwell
        
        List<Book> results = library.searchByAuthor("Orwell");
        assertEquals(2, results.size());
        assertTrue(results.contains(book3));
        assertTrue(results.contains(book4));
    }

    @Test
    @DisplayName("Get all books should return copy of the list")
    void testGetAllBooksReturnsCopy() {
        library.addBook(book1);
        library.addBook(book2);
        
        List<Book> allBooks = library.getAllBooks();
        assertEquals(2, allBooks.size());
        
        // Modifying the returned list should not affect the library
        allBooks.clear();
        assertEquals(2, library.getBookCount());
    }

    @Test
    @DisplayName("Display all books should not crash on empty library")
    void testDisplayAllBooksEmptyLibrary() {
        // This test ensures displayAllBooks() handles empty library gracefully
        assertDoesNotThrow(() -> library.displayAllBooks());
    }

    @Test
    @DisplayName("Display all books should not crash with books")
    void testDisplayAllBooksWithBooks() {
        library.addBook(book1);
        library.addBook(book2);
        
        // This test ensures displayAllBooks() works with books
        assertDoesNotThrow(() -> library.displayAllBooks());
    }

    @Test
    @DisplayName("Library should handle duplicate books")
    void testDuplicateBooks() {
        Book duplicateBook = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925);
        
        library.addBook(book1);
        library.addBook(duplicateBook);
        
        assertEquals(2, library.getBookCount());
        
        // Both books should be equal but distinct objects
        assertEquals(book1, duplicateBook);
        assertNotSame(book1, duplicateBook);
    }

    @Test
    @DisplayName("Remove should only remove first matching book")
    void testRemoveFirstMatchingBook() {
        Book duplicateBook = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925);
        
        library.addBook(book1);
        library.addBook(duplicateBook);
        library.addBook(book2);
        
        assertTrue(library.removeBook("The Great Gatsby"));
        assertEquals(2, library.getBookCount());
        
        // Should still contain one "The Great Gatsby" book
        List<Book> results = library.searchByTitle("The Great Gatsby");
        assertEquals(1, results.size());
    }
} 