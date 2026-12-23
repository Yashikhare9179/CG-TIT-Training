public class CodeThree {
    public static void main(String[] args) {

        int[][] grid = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int n = grid.length;
        boolean found = false;

        for (int i = 0; i < n; i++) {

            int minCol = 0;

            
            for (int j = 1; j < n; j++) {
                if (grid[i][j] < grid[i][minCol]) {
                    minCol = j;
                }
            }

            boolean isMax = true;

            
            for (int k = 0; k < n; k++) {
                if (grid[k][minCol] > grid[i][minCol]) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: "
                    + grid[i][minCol]
                    + " at (Row " + (i + 1)
                    + ", Col " + (minCol + 1) + ")");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point");
        }
    }
}
