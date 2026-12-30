public class Q6_BakeryReceipt {
    public static void main(String[] args) {
        int loaves = 3;
        int buns = 4;
        double loafTotal = loaves * 40.00;
        double bunTotal = buns * 15.00;
        double bagFee = 5.00;
        double total = loafTotal + bunTotal + bagFee;
        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n", loaves, loafTotal);
        System.out.printf("Butter Buns (%d x Rs 15.00): Rs %.2f%n", buns, bunTotal);
        System.out.printf("Carry Bag Fee: Rs %.2f%n", bagFee);
        System.out.printf("Total Payable: Rs %.2f%n", total);
    }
}
