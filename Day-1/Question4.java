import java.util.*;

public class Code4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter time (HH:MM): ");
        String time = sc.nextLine();

        time = time.replaceAll("[^0-9:]", "");
        String[] parts = time.split(":");

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees",
                hour, minute, angle);

        sc.close();
    }
}
