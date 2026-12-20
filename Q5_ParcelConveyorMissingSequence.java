public class Q5_ParcelConveyorMissingSequence {
    public static void main(String[] args) {
        int[] seals = {1, 2, 4, 5, 6};

        int n = seals.length + 1;
        int expected = n * (n + 1) / 2;

        int actual = 0;
        for (int i = 0; i < seals.length; i++) {
            actual += seals[i];
        }

        int missing = expected - actual;
        System.out.println("Missing Seal Number: " + missing);
    }
}
