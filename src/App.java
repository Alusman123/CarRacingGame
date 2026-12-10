import java.util.Scanner;

public class App {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("          CAR RACING GAME");
        System.out.println("====================================");

        double distance = readNumber(
            "\nEnter race distance in meters (e.g., 1000): "
        );

        Race race = new Race(
            "Ultimate Car Championship",
            distance
        );

<<<<<<< HEAD
=======

>>>>>>> 2f79a2225f8a7313734ae258d87f9a8d16ae8534
        Vehicle player = selectCar();

        if (player == null) {
            System.out.println("Thanks for playing!");
            return;
        }

        race.addVehicle(player);

        displayCarDetails(player);

<<<<<<< HEAD

=======
>>>>>>> 2f79a2225f8a7313734ae258d87f9a8d16ae8534
        System.out.println("\n========== ADD OPPONENTS ==========");

        while (true) {

            System.out.println("\n[1] Add Another Car");
            System.out.println("[0] Start Race");

            int option = readInteger("Choose an option: ");

            if (option == 0) {
                break;
            }

            if (option == 1) {

                Vehicle opponent = selectCar();

                if (opponent != null) {
                    race.addVehicle(opponent);
                }

            } else {
                System.out.println("Invalid option!");
            }
        }

        race.displayRaceInfo();

<<<<<<< HEAD

=======
>>>>>>> 2f79a2225f8a7313734ae258d87f9a8d16ae8534
        System.out.println("\n====================================");
        System.out.println("             RACE START!");
        System.out.println("====================================");

        System.out.println("\nYOUR CONTROLS:");
        System.out.println("[A] Accelerate");
        System.out.println("[B] Brake");
        System.out.println("[L] Turn Left");
        System.out.println("[R] Turn Right");
        System.out.println("[T] Activate Turbo");
        System.out.println("[Q] Quit");

        Vehicle winner = null;

        while (winner == null) {

            System.out.print("\nEnter command: ");

            String command = sc.nextLine()
                .trim()
                .toLowerCase();

            switch (command) {

                case "a":
                    player.accelerate();
                    break;

                case "b":
                    player.brake();
                    break;

                case "l":
                    player.turnLeft();
                    break;

                case "r":
                    player.turnRight();
                    break;

                case "t":
                    player.activateTurbo();
                    break;

                case "q":
                    System.out.println("You left the race!");
                    displayStatistics();
                    return;

                default:
                    System.out.println("Invalid command!");
                    continue;
            }

            winner = race.playRound(player);
        }

        System.out.println("\n====================================");
        System.out.println("            RACE FINISHED!");
        System.out.println("====================================");

        System.out.println("WINNER: " + winner.getName());

        if (winner == player) {
            System.out.println("CONGRATULATIONS! YOU WON!");
        } else {
            System.out.println("BETTER LUCK NEXT TIME!");
        }

        displayStatistics();
    }

    private static Vehicle selectCar() {

        System.out.println("\n====================================");
        System.out.println("             SELECT YOUR CAR");
        System.out.println("====================================");

        System.out.println("[1] Ferrari 488 GTB");
        System.out.println("[2] Lamborghini Aventador");
        System.out.println("[3] Porsche 911");
        System.out.println("[4] BMW M4");
        System.out.println("[5] Nissan GTR R35");
        System.out.println("[6] Toyota Supra");
        System.out.println("[7] Ford Mustang");
        System.out.println("[8] Monster Truck");
        System.out.println("[0] Cancel / Exit");

        System.out.println("====================================");

        while (true) {

            int choice = readInteger("Choose your car: ");

            switch (choice) {

                case 1:
                    return new SportsCar(
                        "Ferrari 488 GTB",
                        330, 17,
                        new TurboEngine(670, 1.5)
                    );

                case 2:
                    return new SportsCar(
                        "Lamborghini Aventador",
                        350, 19,
                        new TurboEngine(740, 1.6)
                    );

                case 3:
                    return new SportsCar(
                        "Porsche 911",
                        300, 16,
                        new TurboEngine(450, 1.4)
                    );

                case 4:
                    return new SportsCar(
                        "BMW M4",
                        290, 14,
                        new TurboEngine(480, 1.4)
                    );

                case 5:
                    return new SportsCar(
                        "Nissan GTR R35",
                        315, 18,
                        new TurboEngine(565, 1.5)
                    );

                case 6:
                    return new SportsCar(
                        "Toyota Supra",
                        250, 13,
                        new TurboEngine(382, 1.4)
                    );

                case 7:
                    return new SportsCar(
                        "Ford Mustang",
                        280, 14,
                        new Engine("V8 Engine", 450)
                    );

                case 8:
                    return new Truck(
                        "Monster Truck",
                        120, 5,
                        new Engine("Heavy Duty Engine", 700)
                    );

                case 0:
                    return null;

                default:
                    System.out.println(
                        "Invalid selection! Choose 0-8."
                    );
            }
        }
    }

    private static void displayCarDetails(Vehicle car) {

        System.out.println("\n========== YOUR SELECTED CAR ==========");

        System.out.println("Car Name: " + car.getName());

        System.out.println(
            "Vehicle Type: " +
            car.getClass().getSimpleName()
        );

        System.out.println(
            "Maximum Speed: " + car.getMaxSpeed() + " km/h"
        );

        System.out.println(
            "Engine: " + car.getEngine().getEngineType()
        );

        System.out.println(
            "Horsepower: " + car.getEngine().getHorsepower() + " HP"
        );

        System.out.println("=======================================");
    }

    private static int readInteger(String prompt) {

        while (true) {

            System.out.print(prompt);

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number!");
            }
        }
    }

    private static double readNumber(String prompt) {

        while (true) {

            System.out.print(prompt);

            try {
                double number = Double.parseDouble(
                    sc.nextLine().trim()
                );

                if (Double.isFinite(number) && number > 0) {
                    return number;
                }

                System.out.println("Enter a positive number!");

            } catch (NumberFormatException e) {
                System.out.println("Invalid number!");
            }
        }
    }

    private static void displayStatistics() {

        System.out.println("\n========== GAME STATISTICS ==========");

        System.out.println(
            "Total Vehicles Created: " +
            Vehicle.getTotalVehicles()
        );

        System.out.println(
            "Total Engines Created: " +
            Engine.getTotalEngines()
        );

        System.out.println(
            "Total Races Created: " +
            Race.getTotalRaces()
        );

        System.out.println("=====================================");
    }
}
