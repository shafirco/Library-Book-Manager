package com.library.manager;

import java.util.Objects;

/**
 * Represents a book in the library with title, author, and publication year.
 * This class follows proper encapsulation principles with private fields
 * and public accessor methods.
 */
public class Book {
    private String title;
    private String author;
    private int year;

    /**
     * Creates a new Book with the specified title, author, and year.
     *
     * @param title  the title of the book
     * @param author the author of the book
     * @param year   the publication year of the book
     */
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    /**
     * Gets the title of the book.
     *
     * @return the book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the book.
     *
     * @param title the new title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the author of the book.
     *
     * @return the book author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the book.
     *
     * @param author the new author
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Gets the publication year of the book.
     *
     * @return the publication year
     */
    public int getYear() {
        return year;
    }

    /**
     * Sets the publication year of the book.
     *
     * @param year the new publication year
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Returns a string representation of the book.
     *
     * @return formatted string containing book details
     */
    @Override
    public String toString() {
        return String.format("Book{title='%s', author='%s', year=%d}", title, author, year);
    }

    /**
     * Checks if this book is equal to another object.
     *
     * @param obj the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return year == book.year &&
                Objects.equals(title, book.title) &&
                Objects.equals(author, book.author);
    }

    /**
     * Returns a hash code for this book.
     *
     * @return hash code based on title, author, and year
     */
    @Override
    public int hashCode() {
        return Objects.hash(title, author, year);
    }
} 