
import java.util.Scanner;

public class WaterCharge {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water consumption in kL: ");
        double usage = sc.nextDouble();

        double usageCharge = 0;
        double levy = 0;
        double rebate = 0;
        double total;

        // Calculate usage charge
        if (usage <= 20) {
            usageCharge = usage * 15;
        }
        else if (usage <= 50) {
            usageCharge = (20 * 15) + ((usage - 20) * 28);
        }
        else {
            usageCharge = (20 * 15) + (30 * 28)
                    + ((usage - 50) * 42);
        }

        // Apply rebate or levy
        if (usage < 15) {
            rebate = 100;
        }
        else if (usage > 60) {
            levy = usageCharge * 0.12;
        }

        // Calculate final bill
        total = usageCharge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f%n", usageCharge);
        System.out.printf("Levy (12%%): Rs %.2f%n", levy);
        System.out.printf("Rebate: Rs %.2f%n", rebate);
        System.out.printf("Total: Rs %.2f%n", total);

        sc.close();
    }
}
