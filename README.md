# Library Book Manager 📚

A simple yet elegant console-based library management system built with Java, following object-oriented programming principles. This application allows you to manage a collection of books with features like adding, removing, searching, and displaying books.

## 🎯 Features

- **Add Books**: Add new books to the library with title, author, and publication year
- **Remove Books**: Remove books by title (case-insensitive)
- **Search Functionality**: 
  - Search by title (partial match)
  - Search by author (partial match)
  - Search by publication year
- **Display All Books**: View all books in a formatted list
- **Library Statistics**: View total book count and date range
- **User-Friendly Interface**: Clean console interface with emojis and clear formatting
- **Input Validation**: Robust error handling for user inputs

## 🏗️ Project Structure

```
Library Book Manager/
├── src/
│   ├── main/java/com/library/manager/
│   │   ├── Book.java          # Book entity class
│   │   ├── Library.java       # Library management class
│   │   └── Main.java          # Console application entry point
│   └── test/java/com/library/manager/
│       └── LibraryTest.java   # JUnit tests for Library class
├── pom.xml                    # Maven configuration
├── .gitignore                 # Git ignore rules
└── README.md                  # Project documentation
```

## 🚀 Getting Started

### Prerequisites

- **Java 17** or higher
- **Maven 3.6** or higher

### Installation & Setup

1. **Clone or download the project**
   ```bash
   git clone <repository-url>
   cd Library\ Book\ Manager
   ```

2. **Compile the project**
   ```bash
   mvn compile
   ```

3. **Run tests**
   ```bash
   mvn test
   ```

4. **Run the application**
   ```bash
   mvn exec:java
   ```

### Alternative Command Line Compilation

If you prefer to use the Java compiler directly:

```bash
# Compile all Java files
javac -d target/classes -cp src/main/java src/main/java/com/library/manager/*.java

# Run the application
java -cp target/classes com.library.manager.Main
```

## 📖 Usage Examples

### Starting the Application

When you run the application, you'll see a welcome screen and the main menu:

```
╔══════════════════════════════════════╗
║      Library Book Manager v1.0      ║
║     Welcome to your digital library ║
╚══════════════════════════════════════╝

📚 Sample books have been added to get you started!

════════════════════════════════════════
📚 LIBRARY BOOK MANAGER - MAIN MENU
════════════════════════════════════════
1. ➕ Add a new book
2. ➖ Remove a book
3. 🔍 Search books
4. 📋 Display all books
5. 📊 Library statistics
6. 🚪 Exit
════════════════════════════════════════
Enter your choice (1-6):
```

### Adding a Book

```
➕ ADD NEW BOOK
────────────────────────
Enter book title: The Catcher in the Rye
Enter author name: J.D. Salinger
Enter publication year: 1951
✅ Book added successfully!
📖 Book{title='The Catcher in the Rye', author='J.D. Salinger', year=1951}
```

### Searching for Books

```
🔍 SEARCH BOOKS
───────────────
1. Search by title
2. Search by author
3. Search by year
Choose search type (1-3): 1
Enter title keyword: gatsby

🔍 Search results for title containing 'gatsby':
──────────────────────────────────────────────────
✅ Found 1 book(s):

1. Title: The Great Gatsby
   Author: F. Scott Fitzgerald
   Year: 1925
```

### Viewing All Books

```
=== Library Books ===
Total books: 4
──────────────────────────────────────────────────
1. Title: The Great Gatsby
   Author: F. Scott Fitzgerald
   Year: 1925

2. Title: To Kill a Mockingbird
   Author: Harper Lee
   Year: 1960

3. Title: 1984
   Author: George Orwell
   Year: 1949

4. Title: Pride and Prejudice
   Author: Jane Austen
   Year: 1813
```

## 🧪 Testing

The project includes comprehensive JUnit 5 tests for the `Library` class. Tests cover:

- Adding books (including null validation)
- Removing books (case-insensitive, validation)
- Searching functionality (all search types)
- Edge cases and error conditions
- Library state management

Run tests with:
```bash
mvn test
```

## 🎨 Object-Oriented Design

### Classes and Responsibilities

1. **Book Class** (`Book.java`)
   - **Encapsulation**: Private fields with public getters/setters
   - **Data Model**: Represents a book entity with title, author, and year
   - **Overrides**: `toString()`, `equals()`, and `hashCode()` methods

2. **Library Class** (`Library.java`)
   - **Business Logic**: Manages the collection of books
   - **Separation of Concerns**: Handles all book operations independently
   - **Data Management**: Uses `ArrayList<Book>` for storage
   - **Search Functionality**: Multiple search methods with validation

3. **Main Class** (`Main.java`)
   - **User Interface**: Console-based interaction layer
   - **Input Validation**: Robust error handling for user inputs
   - **Menu System**: Clean, navigable interface

### OOP Principles Applied

- ✅ **Encapsulation**: Private fields with controlled access
- ✅ **Separation of Concerns**: Each class has a single, well-defined responsibility
- ✅ **Modularity**: Classes can be used independently
- ✅ **Abstraction**: Clean interfaces hide implementation details

## 🛠️ Technical Details

- **Language**: Java 17
- **Build Tool**: Maven 3.x
- **Testing Framework**: JUnit 5.9.2
- **Code Style**: Comprehensive JavaDoc documentation
- **Architecture**: Console-based MVC pattern

## 📝 Sample Data

The application comes with pre-loaded sample books:
- The Great Gatsby (F. Scott Fitzgerald, 1925)
- To Kill a Mockingbird (Harper Lee, 1960)
- 1984 (George Orwell, 1949)
- Pride and Prejudice (Jane Austen, 1813)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

Built with ❤️ for learning object-oriented programming in Java.

---

*Happy reading! 📚✨* 