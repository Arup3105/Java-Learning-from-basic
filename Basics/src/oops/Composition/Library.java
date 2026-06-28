package oops.Composition;

import java.util.ArrayList;

public class Library {
    private String name;
    private ArrayList<Book> books;

    Library(String name){
        this.name = name;
        this.books = new ArrayList<>();
    }

    public void addBook(Book b){
        books.add(b);
    }

    public void displayBooks(){
        for (Book b: books){
            b.showBook();
        }
    }
}
