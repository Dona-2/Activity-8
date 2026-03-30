import java.util.Scanner;

// OilSupply class with encapsulation
class OilSupply {

    private String oilType;
    private double currentLiters;
    private double dailyUsage;

    // Constructor
    public OilSupply(String oilType, double currentLiters, double dailyUsage) {
        this.oilType = oilType;
        this.currentLiters = currentLiters;
        this.dailyUsage = dailyUsage;
    }

    // Getters
    public String getOilType() {
        return oilType;
    }

    public double getCurrentLiters() {
        return currentLiters;
    }

    public double getDailyUsage() {
        return dailyUsage;
    }

    // Days of supply
    public double getDaysOfSupply() {
        if (dailyUsage == 0) return Double.POSITIVE_INFINITY;
        return currentLiters / dailyUsage;
    }

    // Status Level
    public String getStatusLevel() {
        double days = getDaysOfSupply();
        if (days < 20) return "RED (Critical)";
        else if (days <= 40) return "YELLOW (Warning)";
        else return "SAFE";
    }

    // Display supply details
    public void displaySupply() {
        System.out.println("Oil Type       : " + oilType);
        System.out.println("Current Liters : " + currentLiters);
        System.out.println("Daily Usage    : " + dailyUsage);
        System.out.printf("Days of Supply : %.2f\n", getDaysOfSupply());
        System.out.println("Status Level   : " + getStatusLevel());

        // Reorder suggestion
        if (getDaysOfSupply() < 60) {
            double requiredLiters = (60 * dailyUsage) - currentLiters;
            System.out.printf("Reorder Suggestion: Add %.2f liters to reach 60 days supply\n", requiredLiters);
        } else {
            System.out.println("Supply is sufficient.");
        }
    }

    // Add supply
    public void addSupply(double liters) {
        if (liters > 0) {
            currentLiters += liters;
            System.out.println("Supply added successfully!");
        } else {
            System.out.println("Invalid amount to add.");
        }
    }

    // Reduce supply
    public void reduceSupply(double liters) {
        if (liters <= 0) {
            System.out.println("Invalid amount to reduce.");
        } else if (liters > currentLiters) {
            System.out.println("Not enough supply!");
        } else {
            currentLiters -= liters;
            System.out.println("Supply reduced successfully!");
        }
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create oil supply objects
        OilSupply oil1 = new OilSupply("Crude Oil", 5000, 80);
        OilSupply oil2 = new OilSupply("Diesel", 3000, 60);
        OilSupply oil3 = new OilSupply("Petrol", 4000, 50);

        int choice;

        do {
            System.out.println("\n=== COUNTRY OIL SUPPLY SYSTEM ===");
            System.out.println("1. View Supply");
            System.out.println("2. Add Supply");
            System.out.println("3. Reduce Supply");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Oil Supply Details ---");
                    oil1.displaySupply();
                    System.out.println();
                    oil2.displaySupply();
                    System.out.println();
                    oil3.displaySupply();
                    break;

                case 2:
                    System.out.print("Select Oil Type (1-Crude, 2-Diesel, 3-Petrol): ");
                    int addChoice = input.nextInt();
                    System.out.print("Enter liters to add: ");
                    double addLiters = input.nextDouble();

                    if (addChoice == 1) oil1.addSupply(addLiters);
                    else if (addChoice == 2) oil2.addSupply(addLiters);
                    else if (addChoice == 3) oil3.addSupply(addLiters);
                    else System.out.println("Invalid oil selection!");
                    break;

                case 3:
                    System.out.print("Select Oil Type (1-Crude, 2-Diesel, 3-Petrol): ");
                    int reduceChoice = input.nextInt();
                    System.out.print("Enter liters to reduce: ");
                    double reduceLiters = input.nextDouble();

                    if (reduceChoice == 1) oil1.reduceSupply(reduceLiters);
                    else if (reduceChoice == 2) oil2.reduceSupply(reduceLiters);
                    else if (reduceChoice == 3) oil3.reduceSupply(reduceLiters);
                    else System.out.println("Invalid oil selection!");
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid menu choice!");
            }

        } while (choice != 4);

        input.close();
        System.out.println("Program Ended.");
    }
}
