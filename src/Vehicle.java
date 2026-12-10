public abstract class Vehicle implements Drivable {

    private String name;
    private double speed;
    private double maxSpeed;
    private double position;
    private Engine engine;

    private static int totalVehicles = 0;

    // Constructor overloading
    public Vehicle(String name, double maxSpeed) {
        this(name, maxSpeed, new Engine());
    }

    public Vehicle(String name, double maxSpeed, Engine engine) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Vehicle name cannot be empty."
            );
        }

        if (!Double.isFinite(maxSpeed) || maxSpeed <= 0) {
            throw new IllegalArgumentException(
                "Maximum speed must be positive."
            );
        }

        if (engine == null) {
            throw new IllegalArgumentException(
                "Engine cannot be null."
            );
        }

        this.name = name;
        this.maxSpeed = maxSpeed;
        this.engine = engine;
        this.speed = 0;
        this.position = 0;

        totalVehicles++;
    }

    // Abstract method
    protected abstract double getAcceleration();

    // Method overloading
    @Override
    public void accelerate() {
        accelerate(1.0);
    }

    public void accelerate(double multiplier) {

        if (!Double.isFinite(multiplier) || multiplier <= 0) {
            System.out.println("Invalid acceleration!");
            return;
        }

        if (!engine.isRunning()) {
            engine.start();
        }

        double acceleration =
            getAcceleration()
            * multiplier
            * engine.getAccelerationMultiplier();

        speed = Math.min(speed + acceleration, maxSpeed);

        engine.afterAcceleration();

        System.out.printf(
            "%s accelerated! Speed: %.1f km/h%n",
            name, speed
        );
    }

    @Override
    public void brake() {
        speed = Math.max(speed - 10, 0);
        System.out.println(name + " is braking!");
    }

    @Override
    public void turnLeft() {
        System.out.println(name + " turns left!");
    }

    @Override
    public void turnRight() {
        System.out.println(name + " turns right!");
    }

    public void move() {
        position += speed / 3.6;
    }

    public boolean activateTurbo() {
        return engine.activateTurbo();
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getSpeed() {
        return speed;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getPosition() {
        return position;
    }

    public Engine getEngine() {
        return engine;
    }

    // Static method
    public static int getTotalVehicles() {
        return totalVehicles;
    }
}
