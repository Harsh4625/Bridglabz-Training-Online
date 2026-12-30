package Day6;

public class Saddle {
    public static void main(String[] args) {
        int[][] grid = {
                {3, 7, 8},
                {9, 11, 13},
                {15, 16, 17}
        };

        for (int i = 0; i < 3; i++) {
            int minCol = 0;

            for (int j = 1; j < 3; j++) {
                if (grid[i][j] < grid[i][minCol]) {
                    minCol = j;
                }
            }

            boolean isMax = true;
            for (int k = 0; k < 3; k++) {
                if (grid[k][minCol] > grid[i][minCol]) {
                    isMax = false;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + grid[i][minCol]
                        + " at (Row " + (i + 1) + ", Col " + (minCol + 1) + ")");
            }
        }
    }
}
