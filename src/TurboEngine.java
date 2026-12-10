public class TurboEngine extends Engine {

    private double turboMultiplier;
    private boolean turboActive;

    public TurboEngine() {
        this(500, 1.5);
    }

    public TurboEngine(int horsepower, double turboMultiplier) {

        super("Turbo Engine", horsepower);

        if (!Double.isFinite(turboMultiplier) ||
            turboMultiplier <= 1.0) {
            throw new IllegalArgumentException(
                "Turbo multiplier must be greater than 1."
            );
        }

        this.turboMultiplier = turboMultiplier;
        this.turboActive = false;
    }

    @Override
    public boolean activateTurbo() {

        if (turboActive) {
            System.out.println("Turbo is already active!");
            return false;
        }

        turboActive = true;
        System.out.println("TURBO ACTIVATED!");
        return true;
    }

    @Override
    public double getAccelerationMultiplier() {
        return turboActive ? turboMultiplier : 1.0;
    }

    @Override
    public void afterAcceleration() {

        if (turboActive) {
            turboActive = false;
            System.out.println("Turbo boost used!");
        }
    }

    public double getTurboMultiplier() {
        return turboMultiplier;
    }
}
