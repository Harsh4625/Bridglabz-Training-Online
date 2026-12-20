public class Q4_RollNumberBatchFrequency {
    public static void main(String[] args) {
        int[] tags = {3, 1, 3, 2, 1, 3, 4};

        for (int i = 0; i < tags.length; i++) {
            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (tags[k] == tags[i]) {
                    alreadyPrinted = true;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            int count = 0;
            for (int j = 0; j < tags.length; j++) {
                if (tags[j] == tags[i]) {
                    count++;
                }
            }

            System.out.println(tags[i] + " -> " + count + " player(s)");
        }
    }
}
