package LLD.Factory;

interface Vehicle{
    void drive();
}
class Car implements Vehicle {

    @Override
    public void drive(){
        System.out.println("The car is running");
    }
}

class Bike implements Vehicle{

    @Override
    public void drive(){
        System.out.println("The bike is running");
    }
}

class Truck implements Vehicle{

    @Override
    public void drive(){
        System.out.println("The trick is running");
    }
}

class VehicleFactory {
public static Vehicle createVehicle(String type) throws IllegalAccessException {
    if(type.equals("car")){
        return new Car();
    }else if(type.equals("bike")){
        return new Bike();
    } else if (type.equals("truck")) {
        return new Truck();
    }
    throw new IllegalArgumentException("unknown Type: "+type);
}
}

class Main{
    public static void main(String[] args) throws IllegalAccessException {
        Vehicle  v1 = VehicleFactory.createVehicle("car");
        Vehicle v2 = VehicleFactory.createVehicle("bike");
        Vehicle v3 = VehicleFactory.createVehicle("truck");

        v1.drive();
        v2.drive();
        v3.drive();
    }
}
