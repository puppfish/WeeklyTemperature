package WeeklyTemperature;
import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperature {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();

        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        for (int i = 0; i < days.size(); i++) {
            System.out.print("Enter average temperature for " + days.get(i) + ": ");
            double temp = scanner.nextDouble();
            temperatures.add(temp);
        }

        scanner.nextLine();

        while (true) {
            System.out.print("\nEnter a day (Monday-Sunday) or type 'week': ");
            String input = scanner.nextLine();

            boolean found = false;

            for (int i = 0; i < days.size(); i++) {
                if (input.equalsIgnoreCase(days.get(i))) {
                    System.out.println(days.get(i) + ": " + temperatures.get(i));
                    found = true;
                    break;
                }
            }

            if (input.equalsIgnoreCase("week")) {
                double total = 0;

                System.out.println("\nWeekly Temperatures:");
                for (int i = 0; i < days.size(); i++) {
                    System.out.println(days.get(i) + ": " + temperatures.get(i));
                    total += temperatures.get(i);
                }

                double average = total / temperatures.size();
                System.out.println("Weekly Average: " + average);
                break;
            }

            if (!found && !input.equalsIgnoreCase("week")) {
                System.out.println("Invalid input.");
            }
        }

        scanner.close();
    }
}