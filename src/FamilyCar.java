public class FamilyCar extends Vehicle {
    public FamilyCar(String name) {
        super(name, 120);
    }

    @Override
    protected double getAcceleration() {
        return 8;
    }
}