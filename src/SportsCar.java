public class SportsCar extends Vehicle {
    public SportsCar(String name) {
        super(name, 200);
    }

    @Override
    protected double getAcceleration() {
        return 15;
    }

    @Override
    public void brake() {
        super.brake();
        System.out.println(getName() + " brakes hard!");
    }
}