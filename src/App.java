import java.util.Scanner;

public class App {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Racing Simulator ===");

        double distance = readNumber("Finish distance (e.g. 500): ");
        Race race = new Race(distance);

        // Player's vehicle
        System.out.println("\nChoose YOUR vehicle:");
        Vehicle player = createVehicle(readType(), readText("Name your vehicle: "));
        race.addVehicle(player);

        // Opponents
        System.out.println("\nAdd opponents (choose 0 to start the race):");
        while (true) {
            int type = readType0();
            if (type == 0) break;
            race.addVehicle(createVehicle(type, readText("Opponent name: ")));
        }

        // Race loop
        System.out.println("\nRace start! Commands: a = accelerate, b = brake, l = left, r = right");
        Vehicle winner = null;
        while (winner == null) {
            System.out.print("\nYour command: ");
            String cmd = sc.nextLine().trim().toLowerCase();

            switch (cmd) {
                case "a": player.accelerate(); break;
                case "b": player.brake(); break;
                case "l": player.turnLeft(); break;
                case "r": player.turnRight(); break;
                default:  System.out.println("Unknown command, you coast this round.");
            }
            winner = race.playRound(player);
        }

        System.out.println("\nWinner: " + winner.getName());
        if (winner == player) {
            System.out.println("You won!");
        }
    }

    // Creates the right subclass based on the choice
    private static Vehicle createVehicle(int type, String name) {
        switch (type) {
            case 1:  return new SportsCar(name);
            case 2:  return new FamilyCar(name);
            default: return new Truck(name);
        }
    }

    private static int readType() {
        int t;
        do {
            t = (int) readNumber("1 = Sports Car, 2 = Family Car, 3 = Truck: ");
        } while (t < 1 || t > 3);
        return t;
    }

    private static int readType0() {
        int t;
        do {
            t = (int) readNumber("0 = Start, 1 = Sports Car, 2 = Family Car, 3 = Truck: ");
        } while (t < 0 || t > 3);
        return t;
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static double readNumber(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}