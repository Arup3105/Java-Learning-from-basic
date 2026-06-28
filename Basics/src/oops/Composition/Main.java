package oops.Composition;

public class Main {
    public static void main(String[] args){
        Author a1 = new Author("Ram", "Horror");
        Author a2 = new Author("Subhas", "History");

        Book b1= new Book("b1", 10.99,a1);
        Book b2 = new Book("b2", 4.99,a2);
        Book b3 = new Book("b3",15.99,a2);

        Library l = new Library("National Library");
        l.addBook(b1);
        l.addBook(b2);
        l.addBook(b3);
        l.displayBooks();
    }
}
