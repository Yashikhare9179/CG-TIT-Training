import java.util.Scanner;

public class Code9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().charAt(0);

        System.out.print("Enter Room Temperature: ");
        int temp = sc.nextInt();

        String mode = "";
        int targetTemp = 0;

        switch (Character.toUpperCase(season)) {

            case 'S':
                if (temp > 28) {
                    mode = "High Cool";
                    targetTemp = 24;
                }
                else if (temp >= 23 && temp <= 28) {
                    mode = "Eco Cool";
                    targetTemp = 26;
                }
                else {
                    mode = "Fan Only";
                    targetTemp = 23;
                }
                System.out.println("Season: Summer");
                break;

            case 'W':
                if (temp < 16) {
                    mode = "High Heat";
                    targetTemp = 22;
                }
                else if (temp >= 16 && temp <= 22) {
                    mode = "Eco Heat";
                    targetTemp = 20;
                }
                else {
                    mode = "Fan Only";
                    targetTemp = 22;
                }
                System.out.println("Season: Winter");
                break;

            default:
                System.out.println("Invalid Season!");
                sc.close();
                return;
        }

        System.out.println("Temp: " + temp + " C -> Mode: " + mode);
        System.out.println("Recommended Target Temperature: " + targetTemp + " C");

        sc.close();
    }
}
