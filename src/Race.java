import java.util.ArrayList;

public class Race {
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private double finishDistance;
    private int round = 0;

    public Race(double finishDistance) {
        this.finishDistance = finishDistance;
    }

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    // Plays one round. The player's vehicle is skipped for auto-acceleration
    // because the player already chose its action. Returns the winner, or null.
    public Vehicle playRound(Vehicle player) {
        round++;
        System.out.println("\n--- Round " + round + " ---");

        Vehicle winner = null;
        for (Vehicle v : vehicles) {
            if (v != player) {
                v.accelerate();   // polymorphism: each type accelerates differently
            }
            v.move();
            System.out.printf("%-12s | speed: %3.0f | position: %4.0f%s%n",
                    v.getName(), v.getSpeed(), v.getPosition(),
                    v == player ? "  <- YOU" : "");

            if (v.getPosition() >= finishDistance
                    && (winner == null || v.getPosition() > winner.getPosition())) {
                winner = v;
            }
        }
        return winner;
    }
}