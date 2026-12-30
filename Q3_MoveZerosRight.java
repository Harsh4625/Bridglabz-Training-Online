public class Q3_MoveZerosRight {
    public static void main(String[] args) {
        int[] counts = {0, 14, 0, 28, 9, 0, 35};
        int write = 0;
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] != 0) {
                counts[write] = counts[i];
                write++;
            }
        }
        while (write < counts.length) {
            counts[write] = 0;
            write++;
        }
        System.out.print("Compacted Row: [");
        for (int i = 0; i < counts.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(counts[i]);
        }
        System.out.println("]");
    }
}
