public class Engine {

    private String engineType;
    private int horsepower;
    private boolean running;

    private static int totalEngines = 0;

    // Default constructor
    public Engine() {
        this("Standard Engine", 150);
    }

    // Overloaded constructor
    public Engine(String engineType, int horsepower) {

        if (horsepower <= 0) {
            throw new IllegalArgumentException(
                "Horsepower must be positive."
            );
        }

        this.engineType = engineType;
        this.horsepower = horsepower;
        this.running = false;

        totalEngines++;
    }

    public void start() {
        running = true;
        System.out.println(engineType + " started!");
    }

    public void stop() {
        running = false;
        System.out.println(engineType + " stopped!");
    }

    public boolean isRunning() {
        return running;
    }

    public String getEngineType() {
        return engineType;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public double getAccelerationMultiplier() {
        return 1.0;
    }

    public void afterAcceleration() {
        // Standard engine behavior
    }

    public boolean activateTurbo() {
        System.out.println("This engine has no turbo!");
        return false;
    }

    public static int getTotalEngines() {
        return totalEngines;
    }
}
