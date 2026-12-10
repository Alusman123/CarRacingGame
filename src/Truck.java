public class Truck extends Vehicle {
    public Truck(String name) {
        super(name, 90);
    }

    @Override
    protected double getAcceleration() {
        return 4;
    }
}