package labprograms.bookdriver01;

class Book {
    //instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    //1.default constructor
    Book() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;

    }
    //2.Parameterized constructor (4 parameters)
    Book(int bookId, String bookName , String author, double price) {
        this.bookId = bookId;
        this.bookName= bookName;
        this.author = author;
        this.price = price;

    }
    //3.Overloaded constructor (2 parameters)
    Book(int bookId,String bookName) {
        this.bookId = bookId;
        this.bookName=bookName;
        this.author="Not Assigned";
        this.price = 0.0;
    }

    //4.overloaded constructor(3 parameters)
    Book(int bookId,String bookName,String author) {
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=0.0;
    }
    //Display method
    void display() {
        System.out.println("Book Id : " + bookId);
        System.out.println("Book Name:" + bookName);
        System.out.println("Author    :" +author);
        System.out.println("price : "+price);
        System.out.println("........................");

    }

}

public class BookDriver {
    public static void main(String[] args) {
        //1.Calling Default Constructor
        Book b1 = new Book();
        //2.Calling parameterized constructor (4 parameters)
        Book b2 = new Book(102, "Effective java", "bhanu");
        //3.
        Book b3= new Book(11,"java");
        //4.Calling overloaded constructour (3 parametres)
        Book b4 = new Book(104,"Effective java","johhabbs bloch");
        //Display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }
}

