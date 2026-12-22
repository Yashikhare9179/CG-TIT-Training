public class Code15 {

    public static void main(String[] args) {

        // Initialize parcel details
        boolean fragile = true;
        boolean perishable = false;
        boolean express = true;
        int distance = 250;

        // Initialize priority score
        int score = 0;

        // Add points based on conditions
        if (fragile) {
            score = score + 40;
        }

        if (perishable) {
            score = score + 50;
        }

        if (express) {
            score = score + 30;
        }

        if (distance > 200) {
            score = score + 20;
        }

        // Assign priority tier
        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        }
        else if (score >= 40) {
            tier = "Tier-2 Fast";
        }
        else {
            tier = "Tier-3 Standard";
        }

        // Display result
        System.out.println("Priority Score: " + score +
                " | Tier: " + tier);
    }
}
