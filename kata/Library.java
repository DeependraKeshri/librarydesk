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


        //check bookId=0
        try{
            Book book3 = new Book(0, "9780134685991", "Effective Java", "Joshua Bloch", 10, 7);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        //check bookId=-1
        try{
            Book book3 = new Book(-1, "9780134685991", "Effective Java", "Joshua Bloch", 10, 7);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        //check isbn=null
        try{
            Book book3 = new Book(5, null, "Effective Java", "Joshua Bloch", 10, 7);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        //check isbn=""
        try{
            Book book3 = new Book(7, "", "Effective Java", "Joshua Bloch", 10, 7);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        //check title="  "
        try{
            Book book3 = new Book(6, "9780134685991", "   ", "Joshua Bloch", 10, 7);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        //check author=null
        try{
            Book book3 = new Book(8, "9780134685991", "Effective Java", null, 10, 7);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        //check totalCopies=-5
        try{
            Book book3 = new Book(5, "9780134685991", "Effective Java", "Joshua Bloch", -5, 7);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        //check totalCopies=10, availableCopies=12
        try{
            Book book3 = new Book(5, "9780134685991", "Effective Java", "Joshua Bloch", 10, 12);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        //check availableCopies=-1
        try{
            Book book3 = new Book(6, "9780134685991", "Effective Java", "Joshua Bloch", 10, -1);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        //check totalCopies=0, availableCopies=0
        Book book3 = new Book(6, "9780134685991", "Effective Java", "Joshua Bloch", 0, 0);
        System.out.println("TotalCopies : " + book3.getTotalCopies());
        System.out.println("AvailableCopies : " + book3.getAvailableCopies());

        //check for quantity = -3
        try{
            book1.borrowBook(-3);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(book1.getAvailableCopies());//7


        //check output after this
        System.out.println();
        System.out.println("TestCases Running");
        System.out.println();

        //Creating the boundaryBook
        Book boundaryBook = new Book(201, "9780134685991", "Effective Java", "Joshua Bloch", 10, 7);

        //TestCase - 1
        try{
            System.out.println("Test 1: borrowBook(7)");
            boundaryBook.borrowBook(7);
            System.out.println("Success");
        }catch (IllegalArgumentException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
        System.out.println("Available copies: "+boundaryBook.getAvailableCopies());

        //TestCase - 2
        try{
            System.out.println("Test 2: borrowBook(1)");
            boundaryBook.borrowBook(1);
        }catch (IllegalStateException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
        System.out.println("Available copies: "+boundaryBook.getAvailableCopies());

        //TestCase - 3
        try{
            System.out.println("Test 3: borrowBook(0)");
            boundaryBook.borrowBook(0);
        }catch (IllegalArgumentException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
        System.out.println("Available copies: "+boundaryBook.getAvailableCopies());

        //TestCase - 4
        try{
            System.out.println("Test 4: borrowBook(-1)");
            boundaryBook.borrowBook(-1);
        }catch (IllegalArgumentException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
        System.out.println("Available copies: "+boundaryBook.getAvailableCopies());

        //TestCase - 5
        try{
            System.out.println("Test 5: returnBook(3)");
            boundaryBook.returnBook(3);
            System.out.println("Success");
        }catch (IllegalArgumentException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
        System.out.println("Available copies: "+boundaryBook.getAvailableCopies());

        //TestCase - 6
        try{
            System.out.println("Test 6: returnBook(4)");
            boundaryBook.returnBook(4);
            System.out.println("Success");
        }catch (IllegalArgumentException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
        System.out.println("Available copies: "+boundaryBook.getAvailableCopies());

        //TestCase - 7
        try{
            System.out.println("Test 7: returnBook(-2)");
            boundaryBook.returnBook(-2);
        }catch (IllegalArgumentException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
        System.out.println("Available copies: "+boundaryBook.getAvailableCopies());

        //TestCase - 8
        try{
            System.out.println("Test 8: Constructor: totalCopies = 10, availableCopies = 12");
            Book book4 = new Book(207, "9780134685991", "Effective Java", "Joshua Bloch", 10, 12);
        }catch (IllegalArgumentException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }

        //TestCase - 9
        try{
            System.out.println("Test 9: Constructor: totalCopies = -5");
            Book book4 = new Book(207, "9780134685991", "Effective Java", "Joshua Bloch", -5, 2);
        }catch (IllegalArgumentException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }

        //TestCase - 10
        try{
            System.out.println("Test 10: Constructor: blank title");
            Book book4 = new Book(207, "9780134685991", "    ", "Joshua Bloch", 10, 2);
        }catch (IllegalArgumentException e){
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }

        System.out.println("Program completed successfully");
    }
}
