package oops.Interfaces;

interface Flyable {
    void fly();  // automatically public and abstract
}

interface Swimmable {
    void swim();
}

// A class can implement MULTIPLE interfaces
class Duck implements Flyable, Swimmable {
    private String name= "Duck";

    void sound() {
        System.out.println(name + " says: Quack!");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying!");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming!");
    }

    public static void main(String[] args){
        Duck d1 = new Duck();
        d1.fly();
        d1.swim();
    }
}
