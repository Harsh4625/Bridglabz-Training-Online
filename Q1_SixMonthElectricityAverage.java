public class Q1_SixMonthElectricityAverage {
    public static void main(String[] args) {
        int[] units = {180, 220, 195, 310, 275, 200};

        int total = 0;
        int peak = 0;

        for (int i = 0; i < 6; i++) {
            total += units[i];
            if (units[i] > units[peak]) {
                peak = i;
            }
        }

        double avg = total / 6.0;
        int count = 0;

        for (int i = 0; i < 6; i++) {
            if (units[i] > avg) {
                count++;
            }
        }

        System.out.println("6-Month Average : " + avg + " units");
        System.out.println("Peak Month : Month " + (peak + 1) + " (" + units[peak] + " units)");
        System.out.println("Above-Average Mos : " + count);
    }
}
