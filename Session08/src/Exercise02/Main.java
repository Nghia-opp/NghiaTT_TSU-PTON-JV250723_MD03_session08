package Exercise02;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota",120);
        Bike bike = new Bike("Yamaha",80);

        car.start();
        car.displayInfo();
        bike.start();
        bike.displayInfo();
    }
}
