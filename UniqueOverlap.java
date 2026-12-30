package Day9;

class UniqueOverlap {
    public static void main(String[] args) {
        int[] shelfA = {10, 20, 20, 30, 50};
        int[] shelfB = {20, 30, 30, 40, 50};
        int[] result = new int[5];
        int count = 0;
        int i = 0;
        int j = 0;
        while (i < shelfA.length && j < shelfB.length) {
            if (shelfA[i] < shelfB[j]) {
                i++;
            } else if (shelfA[i] > shelfB[j]) {
                j++;
            } else {
                if (count == 0 || result[count - 1] != shelfA[i]) {
                    result[count] = shelfA[i];
                    count++;
                }
                i++;
                j++;
            }
        }
        System.out.print("Unique Shared Codes: [");
        for (int k = 0; k < count; k++) {
            if (k > 0) {
                System.out.print(", ");
            }
            System.out.print(result[k]);
        }
        System.out.println("]");
    }
}