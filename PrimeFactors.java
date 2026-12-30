package Day8;
import java.util.Scanner;

class PrimeFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Composite Number:");
        int number = sc.nextInt();
        int n = number;
        System.out.print("Prime Factors of " + number + ": [");
        boolean first = true;

        for (int d = 2; d * d <= n; d++) {
            while (n % d == 0) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(d);
                first = false;
                n = n / d;
            }
        }
        if (n > 1) {
            if (!first) {
                System.out.print(", ");
            }
            System.out.print(n);
        }
        System.out.println("]");
    }
}