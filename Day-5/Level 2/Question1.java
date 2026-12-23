public class CodeOne {
    public static void main(String[] args) {

        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int top = 0, bottom = 2;
        int left = 0, right = 2;

        System.out.print("Spiral Order: [");

        while (top <= bottom && left <= right) {

            // Top row: Left to Right
            for (int i = left; i <= right; i++) {
                System.out.print(grid[top][i]);
                if (top != bottom || i != right)
                    System.out.print(", ");
            }
            top++;

            // Right column: Top to Bottom
            for (int i = top; i <= bottom; i++) {
                System.out.print(grid[i][right]);
                if (i != bottom || left != right)
                    System.out.print(", ");
            }
            right--;

            // Bottom row: Right to Left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(grid[bottom][i]);
                    if (i != left || top != bottom)
                        System.out.print(", ");
                }
                bottom--;
            }

            // Left column: Bottom to Top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(grid[i][left]);
                    if (i != top)
                        System.out.print(", ");
                }
                left++;
            }
        }

        System.out.println("]");
    }
}
