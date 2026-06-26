package obj;

public class Dog {
    String name;
    String breed;
    int age;

    void bark(){
        System.out.println(name + " saya woff");
    };

    public static void main(String[] args){
      Dog d1 = new Dog();
      d1.name = "Jon";
      d1.breed = "Lab";
      d1.age = 4;
      d1.bark();
    };
}
