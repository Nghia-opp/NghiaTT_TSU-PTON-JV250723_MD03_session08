package Exercise02;

public abstract class Vehicle {
    private String name;
    private int speed;

    public Vehicle() {
    }

    public Vehicle(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    public abstract void displayInfo();

    public void start(){
        System.out.println("Vehicle is starting...");
    }
}
