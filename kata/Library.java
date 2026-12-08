package kata;

public class Library{
    public static void main(String args[]){
        Book book1 = new Book(101, "9780134685991", "Effective Java", "Joshua Bloch", 10, 7);
        Book book2 = new Book(102, "9780132350884", "Clean Code", "Robert C. Martin", 5, 3);
        System.out.println("Title of Book1 is : "+ book1.getTitle() +" availableCopies : "+ book1.getAvailableCopies());
        System.out.println("Title of Book2 is : "+ book2.getTitle() +" availableCopies : "+ book2.getAvailableCopies());
        book1.returnBook(1);
        System.out.println("availableCopies of book1 : " + book1.getAvailableCopies());
        System.out.println("availableCopies of book2 : " + book2.getAvailableCopies());
        book1.borrowBook(2);
        book2.borrowBook(2);
        System.out.println("availableCopies of book1 : " + book1.getAvailableCopies());
        System.out.println("availableCopies of book2 : " + book2.getAvailableCopies());
        book1.returnBook(1);
        System.out.println("availableCopies of book1 : " + book1.getAvailableCopies());
        System.out.println("availableCopies of book2 : " + book2.getAvailableCopies());
        try {
            book1.borrowBook(100);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(book1.getAvailableCopies());
        System.out.println(book1.getAuthor());
        try{
            book1.returnBook(4);
        }catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(book1.getAvailableCopies());
        try{
            book1.borrowBook(-1);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(book1.getAvailableCopies());
        try{
            book1.borrowBook(0);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(book1.getAvailableCopies());
        try{
            book1.returnBook(0);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(book1.getAvailableCopies());
        try{
            book1.returnBook(-1);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(book1.getAvailableCopies());
        System.out.println("Program completed successfully");
    }
}
