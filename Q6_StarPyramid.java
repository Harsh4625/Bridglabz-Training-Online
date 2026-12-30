public class Q6_StarPyramid {
    public static void main(String[] args) {
        int rows = 4;
        for (int r = 1; r <= rows; r++) {
            for (int s = 1; s <= rows - r; s++) {
                System.out.print(" ");
            }
            for (int s = 1; s <= 2 * r - 1; s++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
