package kata;
public class Book{
    private int bookId;
    private String isbn;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;
    public int getBookId(){
        return bookId;
    }
    public String getIsbn(){
        return isbn;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public int getTotalCopies(){
        return totalCopies;
    }
    public int getAvailableCopies(){
        return availableCopies;
    }
    //parameterised constructor for setting book details
    public Book(int bookId, String isbn, String title, String author, int totalCopies, int availableCopies){
        if (totalCopies < 0) {
            throw new IllegalArgumentException("Total copies cannot be negative");
        }
        if(availableCopies < 0 || availableCopies > totalCopies){
            throw new IllegalArgumentException("Available copies must be between zero and total copies");
        }
        this.bookId = bookId;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    //this method say borrow is possible or not
    public void borrowBook(int quantity){
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if(availableCopies < quantity){
            throw new IllegalStateException("Insufficient available copies");
        }
        this.availableCopies = availableCopies - quantity;
    }
    //this method says its a valid return or not  
    public void returnBook(int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (quantity > totalCopies - availableCopies){
            throw new IllegalStateException("Return quantity exceeds borrowed copies");
        }
        this.availableCopies = availableCopies + quantity;
    }
}
