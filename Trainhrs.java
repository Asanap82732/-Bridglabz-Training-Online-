public class Trainhrs {
    public static void main(String[] args) {

        int departureHours = 22;
        int departureMinutes = 45;
        int duration = 195;

        int totalMinutes = (departureHours * 60) + departureMinutes;

        totalMinutes = totalMinutes + duration;

        int days = totalMinutes / 1440;

        int remainingMinutes = totalMinutes % 1440;

        int arrivalHours = remainingMinutes / 60;
        int arrivalMinutes = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d", arrivalHours, arrivalMinutes);
        System.out.println(" (+" + days + " day)");
    }
}