public abstract class Vehicle implements Drivable {
    private String name;
    private double speed;
    private double maxSpeed;
    private double position;

    public Vehicle(String name, double maxSpeed) {
        this.name = name;
        this.maxSpeed = maxSpeed;
    }

    // Each subclass decides how fast it accelerates
    protected abstract double getAcceleration();

    @Override
    public void accelerate() {
        speed = Math.min(speed + getAcceleration(), maxSpeed);
    }

    @Override
    public void brake() {
        speed = Math.max(speed - 10, 0);
    }

    @Override
    public void turnLeft() {
        System.out.println(name + " turns left.");
    }

    @Override
    public void turnRight() {
        System.out.println(name + " turns right.");
    }

    public void move() {
        position += speed;
    }

    public String getName() { return name; }
    public double getSpeed() { return speed; }
    public double getPosition() { return position; }
}