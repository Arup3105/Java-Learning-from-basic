package oops.Composition;

public class Book {
    private String title;
    private Double price;
    private Author author;

    Book(String title, Double price,Author author){
        this.title= title;
        this.price = price;
        this.author= author;
    }

    public void showBook(){
        System.out.println("The title is "+ title+ " price is "+price);
        author.displayAuthor();
    }
}
