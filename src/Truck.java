public class Truck extends Vehicle {

    private double acceleration;

    public Truck(String name) {
        this(name, 90, 4, new Engine("Heavy Duty Engine", 300));
    }

    public Truck(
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

    public void activateHeavyMode() {
        System.out.println(getName() + " activated HEAVY MODE!");
    }
}
