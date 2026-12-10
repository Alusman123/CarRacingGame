
public class SportsCar extends Vehicle {

    private double acceleration;

    public SportsCar(String name) {
        this(name, 200, 15, new TurboEngine(500, 1.5));
    }

    public SportsCar(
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

    @Override
    public void brake() {
        super.brake();
        System.out.println("Sports braking system activated!");
    }

    public void activateSportMode() {
        System.out.println(getName() + " activated SPORT MODE!");
    }
}
