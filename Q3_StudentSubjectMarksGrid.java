public class Q3_StudentSubjectMarksGrid {
    public static void main(String[] args) {
        int[][] marks = {{80, 70, 90},
                         {60, 80, 70},
                         {100, 90, 80}};

        for (int i = 0; i < 3; i++) {
            int total = 0;
            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }
            System.out.println("Student " + (i + 1) + " Avg: " + total / 3.0);
        }

        for (int j = 0; j < 3; j++) {
            int total = 0;
            for (int i = 0; i < 3; i++) {
                total += marks[i][j];
            }
            System.out.println("Subject " + (j + 1) + " Avg: " + total / 3.0);
        }
    }
}
