public class CodeTwo{
    public static void main(String[] args) {

        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = grid.length;

        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[i][n - 1 - j];
                grid[i][n - 1 - j] = temp;
            }
        }

        
        System.out.println("Rotated 90 Clockwise:");

        for (int i = 0; i < n; i++) {
            System.out.print("[");
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j]);
                if (j < n - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }
}
