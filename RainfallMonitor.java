import java.util.Random;

public class RainfallMonitor {

    public static void main(String[] args) {

        // (i) Generate 30 random daily rainfall readings between 0 and 60 mm
        double[] rainfall = new double[30];
        Random random = new Random();

        for (int day = 0; day < rainfall.length; day++) {
            rainfall[day] = random.nextDouble() * 60; // 0.0 to 60.0 mm
        }

        // Print the daily readings
        System.out.println("--- Daily Rainfall Readings (mm) ---");
        for (int day = 0; day < rainfall.length; day++) {
            System.out.printf("Day %2d: %6.2f mm%n", day + 1, rainfall[day]);
        }

        // (ii) Compute and display total and average monthly rainfall
        double total = 0;
        for (double reading : rainfall) {
            total += reading;
        }
        double average = total / rainfall.length;

        // (iii) Count wet days (rainfall > 30 mm)
        int wetDays = 0;
        for (double reading : rainfall) {
            if (reading > 30) {
                wetDays++;
            }
        }

        // (iv) Classify the month using if-else-if
        String classification;
        if (total <= 300) {
            classification = "Dry";
        } else if (total < 600) {
            classification = "Normal";
        } else {
            classification = "Flood-risk";
        }

        System.out.println("\n--- Monthly Summary ---");
        System.out.printf("Total rainfall:   %.2f mm%n", total);
        System.out.printf("Average rainfall: %.2f mm/day%n", average);
        System.out.println("Wet days (>30mm): " + wetDays);
        System.out.println("Month classification: " + classification);
    }
}