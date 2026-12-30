package Day8;

class GridMultiplication {
    public static void main(String[] args) {
        int[][] a = {
                {1, 2},
                {3, 4}
        };
        int[][] b = {
                {5, 6},
                {7, 8}
        };
        int[][] result = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                int sum = 0;
                for (int k = 0; k < 2; k++) {
                    sum = sum + a[i][k] * b[k][j];
                }
                result[i][j] = sum;
            }
        }
        System.out.println("Product Grid:");
        for (int i = 0; i < 2; i++) {
            System.out.println("[" + result[i][0] + ", " + result[i][1] + "]");
        }
    }
}