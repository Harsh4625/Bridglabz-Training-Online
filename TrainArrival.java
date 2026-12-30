package Day9;

class TrainArrival {
    public static void main(String[] args) {
        int hour = 22;
        int minute = 45;
        int duration = 195;

        int totalMinutes = hour * 60 + minute + duration;

        int daysAhead = totalMinutes / 1440;
        int remaining = totalMinutes % 1440;

        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;
        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n", arrivalHour, arrivalMinute, daysAhead);
    }
}
