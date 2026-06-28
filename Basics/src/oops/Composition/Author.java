package oops.Composition;

public class Author{
    private String name;
    private String genre;

    Author(String name, String genre){
        this.name = name;
        this.genre = genre;
    }

    public void displayAuthor(){
        System.out.println("Name of the author is "+ name+" and the genre is "+genre);
    }
}
