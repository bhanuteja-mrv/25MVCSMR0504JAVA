package labprograms.bookdriver01;

import java.sql.SQLOutput;

class Book{
    //instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    //1.default constructor
    Book(){
        bookId=101;
        bookName="Unknown";
        author="Unknown";
        price=0.0;
    }
    //2.parameterized constructor(4 parameters)
    Book(int bookId,String bookName,String author,double price){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=price;
    }
    //3.overloaded constructor (3 parameters)
    Book(int bookId, String bookName){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author="Not Assigned";
        this.price=900;
    }
    //4.overloaded constructor (3 parameters)
    Book(int bookId,String bookName,String author){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=0.0;
    }
    //Display method
    void display(){
        System.out.println("Book ID:"+bookId);
        System.out.println("Book Nmae :"+bookName);
        System.out.println("author:"+author);
        System.out.println("price :"+price);
        System.out.println("......................");
    }
}

public class BookDriver {
    public static void main(String[] args) {
        Book b1=new Book();
        Book b2=new Book( 105,"Effective java", "bhanu" );
        Book b3 = new Book(11, "java");
        Book b4=new Book(104,"effective", "bhanu");
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }

}
