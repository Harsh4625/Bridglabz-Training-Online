package Day9;

class ExactChange {
    public static void main(String[] args) {
        int paid = 2000;
        int ticketFare = 637;
        int change = paid - ticketFare;
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        System.out.println("Change Owed: Rs " + change);
        boolean first = true;
        for (int i = 0; i < denominations.length; i++) {
            int count = change / denominations[i];
            change = change % denominations[i];
            if (count > 0) {
                if (!first) {
                    System.out.print(" | ");
                }
                System.out.print(denominations[i] + "x" + count);
                first = false;
            }
        }
        System.out.println();
    }
}