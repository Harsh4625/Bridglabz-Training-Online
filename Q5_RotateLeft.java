public class Q5_RotateLeft {
    public static void main(String[] args) {
        int[] shelf = {10, 20, 30, 40, 50, 60};
        int k = 2;
        k = k % shelf.length;
        int[] rotated = new int[shelf.length];
        for (int i = 0; i < shelf.length; i++) {
            rotated[i] = shelf[(i + k) % shelf.length];
        }
        System.out.print("Updated Shelf: [");
        for (int i = 0; i < rotated.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(rotated[i]);
        }
        System.out.println("]");
    }
}
