package oops.Inheritance;

public class Main {
    public static void main(String[] args){
        Bike b1= new Bike("Honda", 40,true);
        b1.move();
        b1.wheelie();

        Car c1= new Car("Suzuki", 60, 4);
        c1.honk();
        c1.move();
    }
}
