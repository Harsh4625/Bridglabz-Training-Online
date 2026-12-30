public class Q2_PrimeBadges {
    public static void main(String[] args) {
        int count = 0;
        boolean first = true;
        System.out.print("Primes (10-30): [");
        for (int number = 10; number <= 30; number++) {
            boolean isPrime = true;
            for (int divisor = 2; divisor < number; divisor++) {
                if (number % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                if (!first) System.out.print(", ");
                System.out.print(number);
                first = false;
                count++;
            }
        }
        System.out.println("] | Count: " + count);
    }
}
