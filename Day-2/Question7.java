public class Code7 {
    public static void main(String[] args) {

        char room = 'D';
        int nights = 3;
        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;

        double baseRate = 0;

        // Room type selection
        if (room == 'S') {
            baseRate = 2500;
        } else if (room == 'D') {
            baseRate = 4000;
        } else if (room == 'U') {
            baseRate = 7000;
        }

        // Peak season charges
        if (peakSeason) {
            baseRate = baseRate + (baseRate * 0.25);
        }

        // Weekend and breakfast charges
        double nightlyRate = baseRate;

        if (weekend) {
            nightlyRate += 500;
        }

        if (breakfast) {
            nightlyRate += 350;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n",
                nights, totalBill);
    }
}
