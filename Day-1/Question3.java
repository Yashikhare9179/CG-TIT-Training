import java.util.Scanner;

public class Code3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Current Date (dd-MM-yyyy): ");
        String date = sc.nextLine();

        String[] parts = date.split("-");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        int daysInMonth = 0;

        // Check month length
        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                daysInMonth = 31;
                break;

            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;

            case 2:
                // Check leap year
                if ((year % 400 == 0) ||
                    (year % 4 == 0 && year % 100 != 0)) {
                    daysInMonth = 29;
                } else {
                    daysInMonth = 28;
                }
                break;

            default:
                System.out.println("Invalid Month");
                sc.close();
                return;
        }

        // Calculate next date
        day++;

        if (day > daysInMonth) {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        // Display next date
        System.out.printf("Next Date: %02d-%02d-%04d%n",
                          day, month, year);

        sc.close();
    }
}
