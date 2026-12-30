public class Q3_HollowDiamond {
    public static void main(String[] args) {
        int halfHeight = 4;
        for (int i = 1; i <= halfHeight; i++) {
            printRow(halfHeight, i);
        }
        for (int i = halfHeight - 1; i >= 1; i--) {
            printRow(halfHeight, i);
        }
    }

    static void printRow(int halfHeight, int i) {
        for (int s = 1; s <= halfHeight - i; s++) {
            System.out.print(" ");
        }
        System.out.print("*");
        if (i > 1) {
            for (int s = 1; s <= 2 * i - 3; s++) {
                System.out.print(" ");
            }
            System.out.print("*");
        }
        System.out.println();
    }
}
