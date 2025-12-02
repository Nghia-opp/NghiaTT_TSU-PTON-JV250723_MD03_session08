package Exercise01;

public class Cat extends Animals{
    private String furColor;

    public Cat(String furColor) {
        this.furColor = furColor;
    }

    public Cat(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }
    @Override
    public void diplayInfo() {
        super.diplayInfo();
        System.out.println("Mau long: " + furColor);
    }
    @Override
    public String makeSound() {
        return "Meow Meow";
    }
}
