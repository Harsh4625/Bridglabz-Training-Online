package Day8;

class MagicSquareChecker {
    public static void main(String[] args) {
        int[][] grid = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };
        int target = grid[0][0] + grid[0][1] + grid[0][2];
        boolean isMagic = true;
        for (int i = 0; i < 3; i++) {
            int rowSum = grid[i][0] + grid[i][1] + grid[i][2];
            int colSum = grid[0][i] + grid[1][i] + grid[2][i];
            if (rowSum != target || colSum != target) {
                isMagic = false;
                break;
            }
        }
        if (isMagic) {
            int diag1 = grid[0][0] + grid[1][1] + grid[2][2];
            int diag2 = grid[0][2] + grid[1][1] + grid[2][0];
            if (diag1 != target || diag2 != target) {
                isMagic = false;
            }
        }
        if (isMagic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Magic Square Check: Not Magic");
        }
    }
}