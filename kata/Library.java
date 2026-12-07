package kata;

public class Library{
    public static void main(String args[]){
        Book book1=new Book();
        book1.title = "Effective Java";
        System.out.println(book1.title);
        Book book2=new Book();
        book1.bookId=101;
        book2.bookId=102;
        book1.isbn="9780134685991";
        book1.author="Joshua Bloch";
        book1.totalCopies=10;
        book1.availableCopies=7;
        book2.title="Clean Code";
        book2.isbn="9780132350884";
        book2.author="Robert C. Martin";
        book2.totalCopies=5;
        book2.availableCopies=3;
        System.out.println(book1.availableCopies);
        System.out.println(book2.availableCopies);
        book1.availableCopies=6;
        System.out.println(book1.availableCopies);
        System.out.println(book2.availableCopies);
    }
}
/*
After assigning these values:
- Print the title and available copies of both books.
- Change book1.availableCopies to 6.
- Print the available copies of both books again. */