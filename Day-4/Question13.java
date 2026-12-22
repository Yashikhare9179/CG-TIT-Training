public class Code13 {

    public static void main(String[] args) {

        // Step 1: Initialize paid amount and ticket fare
        int paid = 2000;
        int fare = 637;

        // Step 2: Calculate change
        int change = paid - fare;

        System.out.println("Change Owed: Rs " + change);

        // Step 3: Store denominations
        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        // Step 4: Check each denomination
        for (int i = 0; i < notes.length; i++) {

            // Calculate number of notes or coins
            int count = change / notes[i];

            // Print denomination if count is greater than zero
            if (count > 0) {
                System.out.print(notes[i] + "x" + count);

                if (change % notes[i] != 0) {
                    System.out.print(" | ");
                }
            }

            // Update remaining change
            change = change % notes[i];
        }
    }
}
