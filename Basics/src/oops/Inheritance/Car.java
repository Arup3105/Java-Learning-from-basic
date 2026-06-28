package oops.Inheritance;

public class Car extends Vehicle {

    private int numDoors;
    Car(String brand, int speed, int numDoors) {
        super(brand, speed);
        this.numDoors = numDoors;
    }

    void honk(){
        System.out.println("Car is honking");
    }

    @Override
    public void move(){
        System.out.println("The car is moving");
    }

}
