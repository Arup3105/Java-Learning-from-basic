package obj;

public class Car {
    String brand;
    String model;
    int year;
    int speed;

    void accelerate(int amount){
        this.speed = speed+ amount;
        System.out.println("New top speed "+speed);
    }
    public static void main(String[] args){
        Car swift = new Car();
        swift.brand = "Suzuki";
        swift.model = "2025";
        swift.year = 2025;
        swift.speed = 40;

        swift.accelerate(10);
        swift.accelerate(20);

        Car sidan = new Car();
        sidan.brand = "Sidan";
        sidan.model = "2025";
        sidan.year = 2025;
        sidan.speed = 50;

        sidan.accelerate(10);
        sidan.accelerate(20);
    }
}
