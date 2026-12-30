package Day7;
import java.util.Arrays;

public class LongestConsecutiveRun {
    public static void main(String[] args) {
        int[] badges = {100, 4, 200, 1, 3, 2};
        Arrays.sort(badges);

        int currentRun = 1;
        int longestRun = 1;

        for (int i = 1; i < badges.length; i++) {
            if (badges[i] == badges[i - 1]) {
                continue;
            }
            if (badges[i] == badges[i - 1] + 1) {
                currentRun++;
            } else {
                currentRun = 1;
            }
            if (currentRun > longestRun) {
                longestRun = currentRun;
            }
        }

        System.out.println("Longest Consecutive Run Length: " + longestRun);
    }
}
