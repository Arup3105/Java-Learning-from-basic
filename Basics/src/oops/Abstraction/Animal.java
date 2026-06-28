package oops.Abstraction;

abstract class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    abstract void sound();

    void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " says: Woof!");
    }

    public static void main(String[] args){
//        Animal a = new Animal("Cat");
        Dog d = new Dog("Bruno");
        d.sound();
        d.sleep();
    }
}
