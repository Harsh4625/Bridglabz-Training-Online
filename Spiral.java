public class Spiral {
    public static void main(String[] args){
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int [] result = new int[9];
        int index = 0;

        int top = 0;
        int bottom = 2;
        int left = 0;
        int right = 2;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                result[index] = grid[top][i];
                index++;
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                result[index] = grid[i][right];
                index++;
            }
            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result[index] = grid[bottom][i];
                    index++;
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result[index] = grid[i][left];
                    index++;
                }
                left++;
            }
        }

        System.out.print("Spiral Order: [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i < result.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
