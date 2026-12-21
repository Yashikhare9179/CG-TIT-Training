public class Code11 {
    public static void main(String[] args) {

        // Step 1: Initialize static marks
        int sub1 = 92;
        int sub2 = 88;
        int sub3 = 90;

        // Step 2: Calculate percentage
        double percentage = (sub1 + sub2 + sub3) / 3.0;

        // Step 3: Calculate 10-point score
        double score = percentage / 10.0;

        // Step 4: Declare result variable
        String standing;

        // Step 5: Check academic conditions
        if (sub1 < 40 || sub2 < 40 || sub3 < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 &&
                 sub1 >= 50 &&
                 sub2 >= 50 &&
                 sub3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        // Step 6: Display final result
        System.out.printf(
            "Percentage: %.2f%% | Score: %.2f/10 | Standing: %s",
            percentage, score, standing
        );
    }
}
