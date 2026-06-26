package constractor;

public class Person {
    String name;
    int age;
    String city;

    Person(String name,int age, String city){
        this.name = name;
        this.age = age;
        this.city = city;
    }
    Person(String name, int age){
        this.name = name;
        this.age = age;
        this.city= "Unknown";
    }
    void displayInfo(){
        System.out.println("My name is "+name+" my age is "+age+" and i live in "+city);
    }

    public static void main(String[] args){
        Person arup= new Person("Arup",24,"Kolkata");
        arup.displayInfo();

        Person p2 = new Person("Ram", 20);
        p2.displayInfo();
    }
}
