package kata;

public class Book {
    private final int bookId;
    private final String isbn;
    private final String title;
    private final String author;
    private final int totalCopies;
    private int availableCopies;

    public int getBookId() {
        return bookId;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    // Prevents the creation of a Book object with an invalid initial state.
    public Book(int bookId, String isbn, String title, String author, int totalCopies, int availableCopies) {
        if (totalCopies < 0) {
            throw new IllegalArgumentException("Total copies cannot be negative");
        }

        if (availableCopies < 0 || availableCopies > totalCopies) {
            throw new IllegalArgumentException("Available copies must be between zero and total copies");
        }

        if (bookId <= 0) {
            throw new IllegalArgumentException("bookId cannot be zero or negative");
        }

        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("isbn cannot be Null, empty or blank");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title of book cannot be Null, empty or blank");
        }

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author name cannot be Null, empty or blank");
        }

        this.bookId = bookId;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    // Validate before mutation to preserve object state if borrowing fails.
    public void borrowBook(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (availableCopies < quantity) {
            throw new IllegalStateException("Insufficient available copies");
        }
        this.availableCopies = availableCopies - quantity;
    }

    public void returnBook(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        // Prevents available copies from exceeding the total inventory.
        if (quantity > totalCopies - availableCopies) {
            throw new IllegalStateException("Return quantity exceeds borrowed copies");
        }
        this.availableCopies = availableCopies + quantity;
    }
}
