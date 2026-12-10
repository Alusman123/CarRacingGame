public class FamilyCar extends Vehicle {

    private double acceleration;

    public FamilyCar(String name) {
        this(name, 120, 8, new Engine("Family Engine", 180));
    }

    public FamilyCar(
        String name,
        double maxSpeed,
        double acceleration,
        Engine engine
    ) {
        super(name, maxSpeed, engine);

        if (!Double.isFinite(acceleration) || acceleration <= 0) {
            throw new IllegalArgumentException(
                "Acceleration must be positive."
            );
        }

        this.acceleration = acceleration;
    }

    @Override
    protected double getAcceleration() {
        return acceleration;
    }

    public void activateComfortMode() {
        System.out.println(getName() + " activated COMFORT MODE!");
    }
}
