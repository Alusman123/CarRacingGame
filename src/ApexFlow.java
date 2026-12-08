import java.util.*;

interface DiagnosticSystem {
    void runDiagnostic();
}

abstract class Vehicle implements DiagnosticSystem {
    private static int vehicleCounter = 1000;
    private String vehicleID, brand, model, vehicleType;
    private String primaryColor = "Default", secondaryColor = "Default";
    private String wheelType = "Standard Wheels", engine = "Stock Engine";
    private String windowTint = "Clear", lightColor = "White", underglowColor = "Off";
    private boolean spoiler = false;
    private LinkedHashSet<String> accessories = new LinkedHashSet<>();

    public Vehicle(String brand, String model, String vehicleType) {
        this.vehicleID = "APX-" + (++vehicleCounter);
        this.brand = brand;
        this.model = model;
        this.vehicleType = vehicleType;
    }
    public Vehicle(String brand, String model) { this(brand, model, "Sports Car"); }

    public String getVehicleID() { return vehicleID; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public String getVehicleType() { return vehicleType; }
    public String getPrimaryColor() { return primaryColor; }
    public String getSecondaryColor() { return secondaryColor; }
    public String getWheelType() { return wheelType; }
    public String getEngine() { return engine; }
    public String getWindowTint() { return windowTint; }
    public String getLightColor() { return lightColor; }
    public String getUnderglowColor() { return underglowColor; }
    public boolean hasSpoiler() { return spoiler; }
    public Set<String> getAccessories() { return Collections.unmodifiableSet(accessories); }

    public void setPrimaryColor(String color) { primaryColor = color; }
    public void setSecondaryColor(String color) { secondaryColor = color; }
    public void setWheelType(String wheels) { wheelType = wheels; }
    public void setEngine(String engineType) { engine = engineType; }
    public void setWindowTint(String tint) { windowTint = tint; }
    public void setLightColor(String color) { lightColor = color; }
    public void setUnderglowColor(String color) { underglowColor = color; }
    public void setSpoiler(boolean spoiler) { this.spoiler = spoiler; }

    // Method overloading
    public void customize(String color) { primaryColor = color; }
    public void customize(String primary, String secondary) {
        primaryColor = primary; secondaryColor = secondary;
    }
    public void customize(String primary, String secondary, String wheels) {
        primaryColor = primary; secondaryColor = secondary; wheelType = wheels;
    }

    public boolean addAccessory(String accessory) { return accessories.add(accessory); }
    public boolean removeAccessory(String accessory) { return accessories.remove(accessory); }
    public abstract String getPerformanceClass();

    public void displayVehicle() {
        System.out.println("\n========== VEHICLE INFORMATION ==========");
        System.out.println("Vehicle ID       : " + vehicleID);
        System.out.println("Brand            : " + brand);
        System.out.println("Model            : " + model);
        System.out.println("Vehicle Type     : " + vehicleType);
        System.out.println("Performance Class: " + getPerformanceClass());
        System.out.println("\n========== CUSTOMIZATION ==========");
        System.out.println("Primary Color    : " + primaryColor);
        System.out.println("Secondary Color  : " + secondaryColor);
        System.out.println("Wheels           : " + wheelType);
        System.out.println("Engine           : " + engine);
        System.out.println("Window Tint      : " + windowTint);
        System.out.println("Light Color      : " + lightColor);
        System.out.println("Underglow        : " + underglowColor);
        System.out.println("Spoiler          : " + (spoiler ? "Installed" : "Not Installed"));
        System.out.println("\n========== ACCESSORIES ==========");
        if (accessories.isEmpty()) System.out.println("No accessories installed.");
        else for (String accessory : accessories) System.out.println("- " + accessory);
        System.out.println("========================================");
    }
}

class SportsCar extends Vehicle {
    public SportsCar(String brand, String model) { super(brand, model, "Sports Car"); }
    @Override public String getPerformanceClass() { return "High Performance"; }
    @Override public void runDiagnostic() {
        System.out.println("\n========== SPORTS CAR DIAGNOSTIC ==========");
        System.out.println("Vehicle: " + getBrand() + " " + getModel());
        System.out.println("Vehicle Type: Sports Car");
        System.out.println("Performance: " + getPerformanceClass());
        System.out.println("System Status: Diagnostic completed.");
        System.out.println("===========================================");
    }
}

class SUV extends Vehicle {
    public SUV(String brand, String model) { super(brand, model, "SUV / Utility Vehicle"); }
    @Override public String getPerformanceClass() { return "Utility Performance"; }
    @Override public void runDiagnostic() {
        System.out.println("\n========== SUV DIAGNOSTIC ==========");
        System.out.println("Vehicle: " + getBrand() + " " + getModel());
        System.out.println("Vehicle Type: SUV");
        System.out.println("Performance: " + getPerformanceClass());
        System.out.println("System Status: Diagnostic completed.");
        System.out.println("====================================");
    }
}

class Player {
    private static int playerCounter = 1000;
    private String playerID, name, username, experienceLevel, preferredCategory;
    private int diagnosticCount;
    private Vehicle currentVehicle;

    public Player(String name, String username, String experienceLevel, String preferredCategory) {
        this.playerID = "PLY-" + (++playerCounter);
        this.name = name;
        this.username = username;
        this.experienceLevel = experienceLevel;
        this.preferredCategory = preferredCategory;
        this.diagnosticCount = 0;
    }
    public String getPlayerID() { return playerID; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getExperienceLevel() { return experienceLevel; }
    public String getPreferredCategory() { return preferredCategory; }
    public int getDiagnosticCount() { return diagnosticCount; }
    public Vehicle getCurrentVehicle() { return currentVehicle; }
    public void setCurrentVehicle(Vehicle vehicle) { currentVehicle = vehicle; }
    public void incrementDiagnosticCount() { diagnosticCount++; }

    public void displayPlayer() {
        System.out.println("\n========== PLAYER INFORMATION ==========");
        System.out.println("Player ID          : " + playerID);
        System.out.println("Player Name        : " + name);
        System.out.println("Username           : " + username);
        System.out.println("Experience Level   : " + experienceLevel);
        System.out.println("Preferred Category : " + preferredCategory);
        System.out.println("Diagnostics Run    : " + diagnosticCount);
        System.out.println("========================================");
    }
}

public class ApexFlow {
    static Scanner input = new Scanner(System.in);

    // Vehicles are grouped by brand and brands are alphabetically ordered.
    static String[][] VEHICLES = {
        {"Acura", "NSX", "Sports Car"}, {"Acura", "Integra Type S", "Sports Car"}, {"Acura", "MDX Type S", "SUV"},
        {"Aston Martin", "DB11", "Sports Car"}, {"Aston Martin", "DB12", "Sports Car"}, {"Aston Martin", "Vantage", "Sports Car"}, {"Aston Martin", "DBX707", "SUV"},
        {"Audi", "R8", "Sports Car"}, {"Audi", "RS5", "Sports Car"}, {"Audi", "RS7", "Sports Car"}, {"Audi", "RS Q8", "SUV"}, {"Audi", "SQ7", "SUV"},
        {"Bentley", "Continental GT", "Sports Car"}, {"Bentley", "Flying Spur", "Sports Car"}, {"Bentley", "Bentayga", "SUV"},
        {"BMW", "M2", "Sports Car"}, {"BMW", "M3", "Sports Car"}, {"BMW", "M4", "Sports Car"}, {"BMW", "M5", "Sports Car"}, {"BMW", "M8", "Sports Car"}, {"BMW", "X3 M", "SUV"}, {"BMW", "X5 M", "SUV"}, {"BMW", "X6 M", "SUV"},
        {"Bugatti", "Chiron", "Sports Car"}, {"Bugatti", "Divo", "Sports Car"}, {"Bugatti", "Mistral", "Sports Car"},
        {"Chevrolet", "Camaro ZL1", "Sports Car"}, {"Chevrolet", "Corvette C8", "Sports Car"}, {"Chevrolet", "Corvette Z06", "Sports Car"}, {"Chevrolet", "Blazer", "SUV"}, {"Chevrolet", "Tahoe", "SUV"}, {"Chevrolet", "Suburban", "SUV"},
        {"Dodge", "Challenger SRT", "Sports Car"}, {"Dodge", "Charger Hellcat", "Sports Car"}, {"Dodge", "Durango SRT", "SUV"},
        {"Ferrari", "296 GTB", "Sports Car"}, {"Ferrari", "488 GTB", "Sports Car"}, {"Ferrari", "F8 Tributo", "Sports Car"}, {"Ferrari", "SF90 Stradale", "Sports Car"}, {"Ferrari", "Purosangue", "SUV"},
        {"Ford", "Mustang GT", "Sports Car"}, {"Ford", "Mustang Dark Horse", "Sports Car"}, {"Ford", "GT", "Sports Car"}, {"Ford", "Bronco Raptor", "SUV"}, {"Ford", "Explorer ST", "SUV"}, {"Ford", "Ranger Raptor", "SUV"},
        {"Honda", "Civic Type R", "Sports Car"}, {"Honda", "NSX", "Sports Car"}, {"Honda", "CR-V", "SUV"}, {"Honda", "Pilot", "SUV"},
        {"Jaguar", "F-Type", "Sports Car"}, {"Jaguar", "F-Pace SVR", "SUV"}, {"Jaguar", "E-Pace", "SUV"},
        {"Jeep", "Wrangler", "SUV"}, {"Jeep", "Grand Cherokee", "SUV"}, {"Jeep", "Grand Cherokee Trackhawk", "SUV"}, {"Jeep", "Compass", "SUV"},
        {"Lamborghini", "Aventador", "Sports Car"}, {"Lamborghini", "Huracan", "Sports Car"}, {"Lamborghini", "Revuelto", "Sports Car"}, {"Lamborghini", "Urus", "SUV"}, {"Lamborghini", "Urus SE", "SUV"},
        {"Land Rover", "Defender", "SUV"}, {"Land Rover", "Range Rover Sport", "SUV"}, {"Land Rover", "Range Rover", "SUV"},
        {"Lexus", "LC 500", "Sports Car"}, {"Lexus", "RC F", "Sports Car"}, {"Lexus", "LFA", "Sports Car"}, {"Lexus", "LX 600", "SUV"}, {"Lexus", "GX 550", "SUV"}, {"Lexus", "RX 500h", "SUV"},
        {"Maserati", "MC20", "Sports Car"}, {"Maserati", "GranTurismo", "Sports Car"}, {"Maserati", "Grecale", "SUV"}, {"Maserati", "Levante", "SUV"},
        {"Mazda", "MX-5 Miata", "Sports Car"}, {"Mazda", "RX-7", "Sports Car"}, {"Mazda", "CX-5", "SUV"}, {"Mazda", "CX-90", "SUV"},
        {"McLaren", "720S", "Sports Car"}, {"McLaren", "750S", "Sports Car"}, {"McLaren", "Artura", "Sports Car"}, {"McLaren", "765LT", "Sports Car"}, {"McLaren", "P1", "Sports Car"},
        {"Mercedes-AMG", "A45 S", "Sports Car"}, {"Mercedes-AMG", "C63", "Sports Car"}, {"Mercedes-AMG", "GT R", "Sports Car"}, {"Mercedes-AMG", "GT 63 S", "Sports Car"}, {"Mercedes-AMG", "G63", "SUV"}, {"Mercedes-AMG", "GLC 63", "SUV"}, {"Mercedes-AMG", "GLE 63", "SUV"},
        {"Mitsubishi", "Lancer Evolution X", "Sports Car"}, {"Mitsubishi", "Eclipse", "Sports Car"}, {"Mitsubishi", "Pajero", "SUV"}, {"Mitsubishi", "Montero Sport", "SUV"},
        {"Nissan", "370Z", "Sports Car"}, {"Nissan", "GT-R", "Sports Car"}, {"Nissan", "Z", "Sports Car"}, {"Nissan", "Armada", "SUV"}, {"Nissan", "Patrol", "SUV"},
        {"Porsche", "718 Cayman", "Sports Car"}, {"Porsche", "911 Carrera", "Sports Car"}, {"Porsche", "911 GT3", "Sports Car"}, {"Porsche", "911 Turbo S", "Sports Car"}, {"Porsche", "Taycan Turbo", "Sports Car"}, {"Porsche", "Cayenne", "SUV"}, {"Porsche", "Macan", "SUV"},
        {"Subaru", "BRZ", "Sports Car"}, {"Subaru", "WRX STI", "Sports Car"}, {"Subaru", "Forester", "SUV"}, {"Subaru", "Outback", "SUV"},
        {"Tesla", "Roadster", "Sports Car"}, {"Tesla", "Model S Plaid", "Sports Car"}, {"Tesla", "Model X", "SUV"}, {"Tesla", "Model Y", "SUV"},
        {"Toyota", "GR86", "Sports Car"}, {"Toyota", "GR Supra", "Sports Car"}, {"Toyota", "MR2", "Sports Car"}, {"Toyota", "4Runner", "SUV"}, {"Toyota", "Fortuner", "SUV"}, {"Toyota", "Land Cruiser", "SUV"}, {"Toyota", "RAV4", "SUV"},
        {"Volkswagen", "Golf R", "Sports Car"}, {"Volkswagen", "Scirocco", "Sports Car"}, {"Volkswagen", "Tiguan R", "SUV"}, {"Volkswagen", "Touareg", "SUV"}
    };

    static String[] ACCESSORIES = {
        "Turbo Kit", "Performance Exhaust", "Racing Seats", "Carbon Fiber Hood",
        "Front Splitter", "Rear Diffuser", "Side Skirts", "Racing Steering Wheel",
        "Brake Upgrade", "Air Intake System", "Sport Suspension", "Wide Body Kit",
        "Roll Cage", "Performance Intercooler", "Racing Spoiler", "Carbon Fiber Mirrors",
        "Sport Bumper", "Racing Wheels"
    };

    static Player player;
    static boolean systemRunning = true;

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("                  APEXFLOW");
        System.out.println("       DYNAMIC GEAR DOWNSHIFT DIAGNOSTIC");
        System.out.println("==============================================");
        registerPlayer();
        System.out.println("\nPlease select your vehicle.");
        selectVehicle();
        if (player.getCurrentVehicle() == null) {
            System.out.println("No vehicle selected. Exiting APEXFLOW.");
            return;
        }
        while (systemRunning) {
            displayMainMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: selectVehicle(); break;
                case 2: customizeVehicle(); break;
                case 3: manageAccessories(); break;
                case 4: runVehicleDiagnostic(); break;
                case 5: gearRPMDiagnostic(); break;
                case 6: player.getCurrentVehicle().displayVehicle(); break;
                case 7: player.displayPlayer(); break;
                case 8: displaySystemStatus(); break;
                case 0:
                    systemRunning = false;
                    System.out.println("\nThank you for using APEXFLOW!");
                    System.out.println("System shutting down...");
                    break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void registerPlayer() {
        System.out.println("\n==============================================");
        System.out.println("              PLAYER REGISTRATION");
        System.out.println("==============================================");
        String name = readText("Enter your full name: ");
        String username = readText("Create your username: ");
        if (name.isEmpty()) name = "Guest Player";
        if (username.isEmpty()) username = "Guest";

        System.out.println("\n========== EXPERIENCE LEVEL ==========");
        System.out.println("1. Beginner\n2. Intermediate\n3. Advanced\n4. Professional");
        int levelChoice = readInt("Select experience level: ");
        String[] levels = {"Beginner", "Intermediate", "Advanced", "Professional"};
        if (levelChoice < 1 || levelChoice > 4) levelChoice = 1;

        System.out.println("\n========== PREFERRED VEHICLE ==========");
        System.out.println("1. Sports Car\n2. SUV\n3. Both");
        int categoryChoice = readInt("Select preferred category: ");
        String[] categories = {"Sports Car", "SUV", "Both"};
        if (categoryChoice < 1 || categoryChoice > 3) categoryChoice = 3;

        player = new Player(name, username, levels[levelChoice - 1], categories[categoryChoice - 1]);
        System.out.println("\nRegistration Successful!");
        System.out.println("==============================================");
        System.out.println("Player ID        : " + player.getPlayerID());
        System.out.println("Player Name      : " + name);
        System.out.println("Username         : " + username);
        System.out.println("Experience       : " + player.getExperienceLevel());
        System.out.println("Preferred Vehicle: " + player.getPreferredCategory());
        System.out.println("==============================================");
    }

    public static void displayMainMenu() {
        System.out.println("\n==============================================");
        System.out.println("                 APEXFLOW MENU");
        System.out.println("==============================================");
        System.out.println("1. Change Vehicle");
        System.out.println("2. Customize Your Vehicle");
        System.out.println("3. Manage Accessories");
        System.out.println("4. Vehicle Diagnostic");
        System.out.println("5. Gear and RPM Diagnostic");
        System.out.println("6. View Vehicle Information");
        System.out.println("7. View Player Information");
        System.out.println("8. System Status");
        System.out.println("0. Exit");
        System.out.println("==============================================");
    }

    public static void selectVehicle() {
        while (true) {
            System.out.println("\n==============================================");
            System.out.println("               VEHICLE SELECTION");
            System.out.println("==============================================");
            System.out.println("1. Sports Cars\n2. SUVs / Utility Vehicles\n3. All Vehicles\n0. Return to Previous Menu");
            int categoryChoice = readInt("\nSelect vehicle category: ");
            if (categoryChoice == 0) return;
            if (categoryChoice < 1 || categoryChoice > 3) {
                System.out.println("Invalid category.");
                continue;
            }
            String selectedCategory = categoryChoice == 1 ? "Sports Car" : "SUV";
            TreeSet<String> brands = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            for (String[] vehicle : VEHICLES) {
                if (categoryChoice == 3 || vehicle[2].equals(selectedCategory)) brands.add(vehicle[0]);
            }
            ArrayList<String> brandList = new ArrayList<>(brands);
            System.out.println("\n========== AVAILABLE BRANDS ==========");
            for (int i = 0; i < brandList.size(); i++) System.out.println((i + 1) + ". " + brandList.get(i));
            System.out.println("0. Back to Categories");
            int brandChoice = readInt("\nSelect a brand: ");
            if (brandChoice == 0) continue;
            if (brandChoice < 1 || brandChoice > brandList.size()) {
                System.out.println("Invalid brand selection.");
                continue;
            }
            String selectedBrand = brandList.get(brandChoice - 1);
            ArrayList<String[]> availableCars = new ArrayList<>();
            for (String[] vehicle : VEHICLES) {
                boolean correctBrand = vehicle[0].equals(selectedBrand);
                boolean correctCategory = categoryChoice == 3 || vehicle[2].equals(selectedCategory);
                if (correctBrand && correctCategory) availableCars.add(vehicle);
            }
            System.out.println("\n========== " + selectedBrand.toUpperCase() + " VEHICLES ==========");
            for (int i = 0; i < availableCars.size(); i++) {
                String[] car = availableCars.get(i);
                System.out.println((i + 1) + ". " + car[1] + " (" + car[2] + ")");
            }
            System.out.println("0. Back to Brands");
            int carChoice = readInt("\nSelect your vehicle: ");
            if (carChoice == 0) continue;
            if (carChoice < 1 || carChoice > availableCars.size()) {
                System.out.println("Invalid vehicle selection.");
                continue;
            }
            String[] selectedCar = availableCars.get(carChoice - 1);
            Vehicle vehicle = selectedCar[2].equals("SUV")
                    ? new SUV(selectedCar[0], selectedCar[1])
                    : new SportsCar(selectedCar[0], selectedCar[1]);
            player.setCurrentVehicle(vehicle);
            System.out.println("\n========== VEHICLE SELECTION SUCCESSFUL ==========");
            System.out.println("Vehicle ID   : " + vehicle.getVehicleID());
            System.out.println("Brand        : " + vehicle.getBrand());
            System.out.println("Model        : " + vehicle.getModel());
            System.out.println("Vehicle Type : " + vehicle.getVehicleType());
            System.out.println("==================================================");
            return;
        }
    }

    public static void customizeVehicle() {
        Vehicle vehicle = player.getCurrentVehicle();
        if (vehicle == null) { System.out.println("Please select a vehicle first."); return; }
        boolean customizing = true;
        while (customizing) {
            System.out.println("\n========== VEHICLE CUSTOMIZATION ==========");
            System.out.println("1. Change Primary Color\n2. Change Secondary Color\n3. Change Wheels\n4. Change Engine");
            System.out.println("5. Install Spoiler\n6. Remove Spoiler\n7. Change Window Tint\n8. Change Light Color\n9. Change Underglow Color\n0. Back to Main Menu");
            int choice = readInt("\nChoose customization: ");
            switch (choice) {
                case 1: vehicle.setPrimaryColor(readText("Enter primary color: ")); System.out.println("Primary color updated!"); break;
                case 2: vehicle.setSecondaryColor(readText("Enter secondary color: ")); System.out.println("Secondary color updated!"); break;
                case 3: {
                    String[] wheels = {"Racing Wheels", "Sport Wheels", "Forged Wheels", "Classic Wheels"};
                    System.out.println("\nAvailable Wheels:");
                    for (int i = 0; i < wheels.length; i++) System.out.println((i + 1) + ". " + wheels[i]);
                    int selected = readInt("Select wheels: ");
                    if (selected >= 1 && selected <= wheels.length) { vehicle.setWheelType(wheels[selected - 1]); System.out.println("Wheels updated!"); }
                    else System.out.println("Invalid selection.");
                    break;
                }
                case 4: {
                    String[] engines = {"V6 Engine", "V8 Engine", "V10 Engine", "V12 Engine", "Twin Turbo Engine", "Hybrid Engine"};
                    System.out.println("\nAvailable Engines:");
                    for (int i = 0; i < engines.length; i++) System.out.println((i + 1) + ". " + engines[i]);
                    int selected = readInt("Select engine: ");
                    if (selected >= 1 && selected <= engines.length) { vehicle.setEngine(engines[selected - 1]); System.out.println("Engine updated!"); }
                    else System.out.println("Invalid selection.");
                    break;
                }
                case 5: vehicle.setSpoiler(true); System.out.println("Spoiler installed!"); break;
                case 6: vehicle.setSpoiler(false); System.out.println("Spoiler removed!"); break;
                case 7: vehicle.setWindowTint(readText("Enter window tint color/type: ")); System.out.println("Window tint updated!"); break;
                case 8: vehicle.setLightColor(readText("Enter light color: ")); System.out.println("Light color updated!"); break;
                case 9: vehicle.setUnderglowColor(readText("Enter underglow color: ")); System.out.println("Underglow updated!"); break;
                case 0: customizing = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    public static void manageAccessories() {
        Vehicle vehicle = player.getCurrentVehicle();
        if (vehicle == null) { System.out.println("Please select a vehicle first."); return; }
        boolean managing = true;
        while (managing) {
            System.out.println("\n========== ACCESSORY MANAGEMENT ==========");
            System.out.println("1. View Available Accessories\n2. Add Multiple Accessories\n3. Remove Accessory\n4. View Installed Accessories\n0. Back to Main Menu");
            int choice = readInt("\nEnter choice: ");
            switch (choice) {
                case 1: displayAccessories(); break;
                case 2:
                    displayAccessories();
                    System.out.print("\nEnter accessory numbers separated by spaces: ");
                    String selections = input.nextLine().trim();
                    if (selections.isEmpty()) { System.out.println("No accessories selected."); break; }
                    for (String number : selections.split("\\s+")) {
                        try {
                            int index = Integer.parseInt(number);
                            if (index >= 1 && index <= ACCESSORIES.length) {
                                String accessory = ACCESSORIES[index - 1];
                                if (vehicle.addAccessory(accessory)) System.out.println(accessory + " successfully added.");
                                else System.out.println(accessory + " is already installed.");
                            } else System.out.println("Invalid accessory number: " + number);
                        } catch (NumberFormatException e) { System.out.println("Invalid input: " + number); }
                    }
                    break;
                case 3: removeAccessory(vehicle); break;
                case 4: displayInstalledAccessories(vehicle); break;
                case 0: managing = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    public static void displayAccessories() {
        System.out.println("\n========== AVAILABLE ACCESSORIES ==========");
        for (int i = 0; i < ACCESSORIES.length; i++) System.out.println((i + 1) + ". " + ACCESSORIES[i]);
    }

    public static void removeAccessory(Vehicle vehicle) {
        displayInstalledAccessories(vehicle);
        if (vehicle.getAccessories().isEmpty()) return;
        String accessory = readText("\nEnter the exact accessory name to remove: ");
        if (vehicle.removeAccessory(accessory)) System.out.println(accessory + " successfully removed.");
        else System.out.println("Accessory not found.");
    }

    public static void displayInstalledAccessories(Vehicle vehicle) {
        System.out.println("\n========== INSTALLED ACCESSORIES ==========");
        if (vehicle.getAccessories().isEmpty()) { System.out.println("No accessories installed."); return; }
        for (String accessory : vehicle.getAccessories()) System.out.println("- " + accessory);
    }

    public static void runVehicleDiagnostic() {
        Vehicle vehicle = player.getCurrentVehicle();
        if (vehicle == null) { System.out.println("Please select a vehicle first."); return; }
        vehicle.runDiagnostic();
        player.incrementDiagnosticCount();
    }

    public static void gearRPMDiagnostic() {
        Vehicle vehicle = player.getCurrentVehicle();
        if (vehicle == null) { System.out.println("Please select a vehicle first."); return; }
        System.out.println("\n==============================================");
        System.out.println("             GEAR AND RPM DIAGNOSTIC");
        System.out.println("==============================================");
        System.out.println("CLASSROOM SIMULATION ONLY");
        double speed = readDouble("\nEnter simulated speed (km/h): ");
        double rpm = readDouble("Enter current RPM: ");
        int gear = readInt("Enter current gear (1-6): ");
        if (speed < 0 || speed > 300 || rpm < 0 || rpm > 10000 || gear < 1 || gear > 6) {
            System.out.println("\nInvalid input.");
            System.out.println("Speed must be 0-300 km/h.");
            System.out.println("RPM must be 0-10000.");
            System.out.println("Gear must be between 1 and 6.");
            return;
        }
        double expectedRPM = getExpectedRPM(speed, gear);
        double tolerance = expectedRPM * 0.10;
        System.out.println("\n========== DIAGNOSTIC RESULT ==========");
        System.out.println("Vehicle          : " + vehicle.getBrand() + " " + vehicle.getModel());
        System.out.println("Simulated Speed  : " + speed + " km/h");
        System.out.println("Current RPM      : " + rpm);
        System.out.println("Current Gear     : " + gear);
        System.out.printf("Expected RPM     : %.2f%n", expectedRPM);
        System.out.printf("RPM Tolerance    : +/- %.2f%n", tolerance);
        if (Math.abs(rpm - expectedRPM) <= tolerance) {
            System.out.println("Gear Status      : MATCH");
            System.out.println("Result           : RPM is within the simulated range.");
        } else {
            System.out.println("Gear Status      : MISMATCH");
            System.out.println("Result           : RPM is outside the simulated range.");
        }
        if (gear > 1) System.out.printf("Lower Gear Estimate (Gear %d): %.2f RPM%n", gear - 1, getExpectedRPM(speed, gear - 1));
        else System.out.println("Lower Gear Estimate: Not available.");
        if (gear < 6) System.out.printf("Higher Gear Estimate (Gear %d): %.2f RPM%n", gear + 1, getExpectedRPM(speed, gear + 1));
        else System.out.println("Higher Gear Estimate: Not available.");
        System.out.println("=======================================");
        System.out.println("Note: RPM estimates use fictional classroom reference values.");
        player.incrementDiagnosticCount();
    }

    public static double getExpectedRPM(double speed, int gear) {
        double[] gearMultiplier = {0, 1.35, 1.20, 1.10, 1.00, 0.90, 0.82};
        return (speed * 34) * gearMultiplier[gear];
    }

    public static void displaySystemStatus() {
        System.out.println("\n========== APEXFLOW SYSTEM STATUS ==========");
        System.out.println("System Name       : APEXFLOW");
        System.out.println("System Status     : ONLINE");
        System.out.println("Diagnostic Module : ACTIVE");
        System.out.println("Gear/RPM Module   : ACTIVE");
        System.out.println("Customization     : ACTIVE");
        System.out.println("Accessory Module  : ACTIVE");
        System.out.println("Player Module     : ACTIVE");
        if (player.getCurrentVehicle() != null) {
            System.out.println("Selected Vehicle  : " + player.getCurrentVehicle().getBrand() + " " + player.getCurrentVehicle().getModel());
        } else System.out.println("Selected Vehicle  : None");
        System.out.println("Diagnostics Run   : " + player.getDiagnosticCount());
        System.out.println("============================================");
    }

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try { return Integer.parseInt(input.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }

    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (Double.isFinite(value)) return value;
                System.out.println("Please enter a finite number.");
            } catch (NumberFormatException e) { System.out.println("Please enter a valid number."); }
        }
    }

    public static String readText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }
}
