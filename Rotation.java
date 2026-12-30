package Day6;

public class Rotation {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 3; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        for (int i = 0; i < 3; i++) {
            int temp = grid[i][0];
            grid[i][0] = grid[i][2];
            grid[i][2] = temp;
        }

        System.out.println("Rotated 90 Clockwise:");
        for (int i = 0; i < 3; i++) {
            System.out.print("[");
            for (int j = 0; j < 3; j++) {
                System.out.print(grid[i][j]);
                if (j < 2) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }
}
