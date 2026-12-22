public class Code14 {

    public static void main(String[] args) {

        // Departure time
        int hour = 22;
        int minute = 45;

        // Travel duration
        int duration = 195;

        // Convert departure time into total minutes
        int totalMinutes = (hour * 60) + minute;

        // Add travel duration
        totalMinutes = totalMinutes + duration;

        // Calculate day offset
        int days = totalMinutes / 1440;

        // Calculate remaining minutes
        int remainingMinutes = totalMinutes % 1440;

        // Convert remaining minutes into hours and minutes
        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        // Display arrival time
        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                arrivalHour, arrivalMinute, days);
    }
}
