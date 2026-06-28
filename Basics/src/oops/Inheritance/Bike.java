package oops.Inheritance;

public class Bike extends Vehicle{
    private boolean hasCarrier;

    Bike(String brand, int speed, boolean hasCarrier){
        super(brand, speed);
        this.hasCarrier = hasCarrier;
    }

    void wheelie(){
        System.out.println("The bike is doing a wheelie");
    }

    @Override
    public void move(){
        System.out.println("the Bike is moving");
    }
}
