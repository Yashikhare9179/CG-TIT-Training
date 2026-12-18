import java.util.Scanner;

public class Code2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Is Cargo Hazardous? (Yes/No): ");
        String hazardous = sc.next();

        System.out.print("Is Priority Overnight? (Yes/No): ");
        String priority = sc.next();

        double rate = 0;

        // Zone rates
        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone");
                sc.close();
                return;
        }

        // Calculate base charge
        double baseCharge = weight * rate;

        // Heavy load fee
        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        // Hazard escort fee
        double hazardFee = 0;
        if (hazardous.equalsIgnoreCase("Yes")) {
            hazardFee = 500;
        }

        // Combined charge
        double total = baseCharge + heavyFee + hazardFee;

        // Priority multiplier
        if (priority.equalsIgnoreCase("Yes")) {
            total = total * 1.25;
        }

        // Display output
        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total : Rs %.2f%n", total);

        sc.close();
    }
}
