package com.library.manager;

import java.util.List;
import java.util.Scanner;

/**
 * Main entry point for the Library Book Manager application.
 * Provides a console-based user interface for managing library books.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      Library Book Manager v1.0      ║");
        System.out.println("║     Welcome to your digital library ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // Add some sample books for demonstration
        addSampleBooks();

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    addBookMenu();
                    break;
                case 2:
                    removeBookMenu();
                    break;
                case 3:
                    searchBooksMenu();
                    break;
                case 4:
                    library.displayAllBooks();
                    break;
                case 5:
                    displayStatistics();
                    break;
                case 6:
                    running = false;
                    System.out.println("\nThank you for using Library Book Manager!");
                    System.out.println("Have a great day! 📚");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please select a number between 1 and 6.");
            }

            if (running) {
                pressEnterToContinue();
            }
        }

        scanner.close();
    }

    /**
     * Displays the main menu options.
     */
    private static void displayMenu() {
        System.out.println("\n" + "═".repeat(40));
        System.out.println("📚 LIBRARY BOOK MANAGER - MAIN MENU");
        System.out.println("═".repeat(40));
        System.out.println("1. ➕ Add a new book");
        System.out.println("2. ➖ Remove a book");
        System.out.println("3. 🔍 Search books");
        System.out.println("4. 📋 Display all books");
        System.out.println("5. 📊 Library statistics");
        System.out.println("6. 🚪 Exit");
        System.out.println("═".repeat(40));
        System.out.print("Enter your choice (1-6): ");
    }

    /**
     * Gets user's menu choice with input validation.
     *
     * @return the user's choice as an integer
     */
    private static int getUserChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            return choice;
        } catch (NumberFormatException e) {
            return -1; // Invalid choice
        }
    }

    /**
     * Handles the add book functionality.
     */
    private static void addBookMenu() {
        System.out.println("\n➕ ADD NEW BOOK");
        System.out.println("─".repeat(20));

        System.out.print("Enter book title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("❌ Title cannot be empty!");
            return;
        }

        System.out.print("Enter author name: ");
        String author = scanner.nextLine().trim();
        if (author.isEmpty()) {
            System.out.println("❌ Author name cannot be empty!");
            return;
        }

        System.out.print("Enter publication year: ");
        try {
            int year = Integer.parseInt(scanner.nextLine().trim());
            if (year < 0 || year > 2024) {
                System.out.println("❌ Please enter a valid year (0-2024)!");
                return;
            }

            Book newBook = new Book(title, author, year);
            if (library.addBook(newBook)) {
                System.out.println("✅ Book added successfully!");
                System.out.println("📖 " + newBook);
            } else {
                System.out.println("❌ Failed to add book!");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid year format! Please enter a number.");
        }
    }

    /**
     * Handles the remove book functionality.
     */
    private static void removeBookMenu() {
        System.out.println("\n➖ REMOVE BOOK");
        System.out.println("─".repeat(15));

        if (library.isEmpty()) {
            System.out.println("❌ The library is empty. No books to remove.");
            return;
        }

        System.out.print("Enter the title of the book to remove: ");
        String title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("❌ Title cannot be empty!");
            return;
        }

        if (library.removeBook(title)) {
            System.out.println("✅ Book '" + title + "' removed successfully!");
        } else {
            System.out.println("❌ Book with title '" + title + "' not found.");
        }
    }

    /**
     * Handles the search books functionality.
     */
    private static void searchBooksMenu() {
        System.out.println("\n🔍 SEARCH BOOKS");
        System.out.println("─".repeat(15));
        System.out.println("1. Search by title");
        System.out.println("2. Search by author");
        System.out.println("3. Search by year");
        System.out.print("Choose search type (1-3): ");

        int searchType = getUserChoice();
        List<Book> results;

        switch (searchType) {
            case 1:
                System.out.print("Enter title keyword: ");
                String titleKeyword = scanner.nextLine().trim();
                results = library.searchByTitle(titleKeyword);
                displaySearchResults(results, "title containing '" + titleKeyword + "'");
                break;
            case 2:
                System.out.print("Enter author keyword: ");
                String authorKeyword = scanner.nextLine().trim();
                results = library.searchByAuthor(authorKeyword);
                displaySearchResults(results, "author containing '" + authorKeyword + "'");
                break;
            case 3:
                System.out.print("Enter publication year: ");
                try {
                    int year = Integer.parseInt(scanner.nextLine().trim());
                    results = library.searchByYear(year);
                    displaySearchResults(results, "published in " + year);
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid year format!");
                }
                break;
            default:
                System.out.println("❌ Invalid search type!");
        }
    }

    /**
     * Displays search results.
     *
     * @param results the list of books found
     * @param criteria the search criteria description
     */
    private static void displaySearchResults(List<Book> results, String criteria) {
        System.out.println("\n🔍 Search results for " + criteria + ":");
        System.out.println("─".repeat(50));

        if (results.isEmpty()) {
            System.out.println("❌ No books found matching the criteria.");
        } else {
            System.out.println("✅ Found " + results.size() + " book(s):");
            System.out.println();
            for (int i = 0; i < results.size(); i++) {
                Book book = results.get(i);
                System.out.printf("%d. Title: %s%n", i + 1, book.getTitle());
                System.out.printf("   Author: %s%n", book.getAuthor());
                System.out.printf("   Year: %d%n", book.getYear());
                System.out.println();
            }
        }
    }

    /**
     * Displays library statistics.
     */
    private static void displayStatistics() {
        System.out.println("\n📊 LIBRARY STATISTICS");
        System.out.println("─".repeat(25));
        System.out.println("Total books: " + library.getBookCount());
        System.out.println("Library status: " + (library.isEmpty() ? "Empty" : "Contains books"));

        if (!library.isEmpty()) {
            List<Book> allBooks = library.getAllBooks();
            int oldestYear = allBooks.stream().mapToInt(Book::getYear).min().orElse(0);
            int newestYear = allBooks.stream().mapToInt(Book::getYear).max().orElse(0);
            
            System.out.println("Oldest book year: " + oldestYear);
            System.out.println("Newest book year: " + newestYear);
        }
    }

    /**
     * Adds sample books to demonstrate the application.
     */
    private static void addSampleBooks() {
        library.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925));
        library.addBook(new Book("To Kill a Mockingbird", "Harper Lee", 1960));
        library.addBook(new Book("1984", "George Orwell", 1949));
        library.addBook(new Book("Pride and Prejudice", "Jane Austen", 1813));
        System.out.println("📚 Sample books have been added to get you started!");
    }

    /**
     * Pauses execution until user presses Enter.
     */
    private static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
} 