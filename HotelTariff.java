
import java.util.Scanner;

public class HotelTariff {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double baseRate = 0;

        if (room == 'S') {
            baseRate = 2500;
        } else if (room == 'D') {
            baseRate = 4000;
        } else if (room == 'U') {
            baseRate = 7000;
        } else {
            System.out.println("Invalid Room Type");
            return;
        }

        double nightlyRate = baseRate;

        if (peak) {
            nightlyRate = nightlyRate + (baseRate * 0.25);
        }

        if (weekend) {
            nightlyRate = nightlyRate + 500;
        }

        if (breakfast) {
            nightlyRate = nightlyRate + 350;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("3-Night Total: Rs %.2f%n", totalBill);

        sc.close();
    }
}
