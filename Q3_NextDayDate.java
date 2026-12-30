public class Q3_NextDayDate {
    public static void main(String[] args) {
        int day = 28;
        int month = 2;
        int year = 2024;
        int daysInMonth;
        if (month == 2) {
            if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) daysInMonth = 29;
            else daysInMonth = 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else {
            daysInMonth = 31;
        }
        day++;
        if (day > daysInMonth) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }
        System.out.printf("Next Date: %02d-%02d-%d%n", day, month, year);
    }
}
