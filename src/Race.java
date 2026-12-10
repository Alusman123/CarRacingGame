import java.util.ArrayList;

public class Race {

    private ArrayList<Vehicle> vehicles;
    private double finishDistance;
    private String raceName;
    private int round;

    private static int totalRaces = 0;

    // Constructor overloading
    public Race(double finishDistance) {
        this("Car Racing Championship", finishDistance);
    }

    public Race(String raceName, double finishDistance) {

        if (raceName == null || raceName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Race name cannot be empty."
            );
        }

        if (!Double.isFinite(finishDistance) ||
            finishDistance <= 0) {
            throw new IllegalArgumentException(
                "Finish distance must be positive."
            );
        }

        this.raceName = raceName;
        this.finishDistance = finishDistance;
        this.vehicles = new ArrayList<>();
        this.round = 0;

        totalRaces++;
    }

    // Method overloading
    public void addVehicle(Vehicle vehicle) {
        addVehicle(vehicle, true);
    }

    public void addVehicle(Vehicle vehicle, boolean announce) {

        if (vehicle == null || vehicles.contains(vehicle)) {
            System.out.println("Invalid or duplicate vehicle!");
            return;
        }

        vehicles.add(vehicle);

        if (announce) {
            System.out.println(
                vehicle.getName() + " joined the race!"
            );
        }
    }

    public Vehicle playRound(Vehicle player) {

        round++;

        System.out.println("\n========== ROUND " + round + " ==========");

        Vehicle winner = null;

        for (Vehicle vehicle : vehicles) {

            // Opponents are controlled by the computer
            if (vehicle != player) {
                vehicle.accelerate();
            }

            vehicle.move();

            System.out.printf(
                "%-25s Speed: %6.1f km/h | Distance: %7.1f m%n",
                vehicle.getName(),
                vehicle.getSpeed(),
                vehicle.getPosition()
            );

            if (vehicle.getPosition() >= finishDistance) {

                if (winner == null ||
                    vehicle.getPosition() > winner.getPosition()) {
                    winner = vehicle;
                }
            }
        }

        return winner;
    }

    public void displayRaceInfo() {

        System.out.println("\n========== RACE INFORMATION ==========");
        System.out.println("Race: " + raceName);
        System.out.println("Finish Distance: " + finishDistance + " meters");
        System.out.println("Number of Cars: " + vehicles.size());
    }

    public static int getTotalRaces() {
        return totalRaces;
    }
}

