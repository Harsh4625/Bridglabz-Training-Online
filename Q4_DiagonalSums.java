public class Q4_DiagonalSums {
    public static void main(String[] args) {
        int[][] grid = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };
        int primary = 0;
        int secondary = 0;
        for (int i = 0; i < grid.length; i++) {
            primary = primary + grid[i][i];
            secondary = secondary + grid[i][grid.length - 1 - i];
        }
        System.out.println("Primary Diagonal: " + primary);
        System.out.println("Secondary Diagonal: " + secondary);
    }
}
