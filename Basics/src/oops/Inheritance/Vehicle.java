package oops.Inheritance;

public class Vehicle {
    protected String brand;
    protected int speed;

    Vehicle(String brand, int speed){
        this.brand = brand;
        this.speed = speed;
    }
    public void move(){
        System.out.println(brand+ " is moving at "+ speed+ " km/h");
    }
}