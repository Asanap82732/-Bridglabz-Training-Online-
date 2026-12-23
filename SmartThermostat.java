import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().charAt(0);

        System.out.print("Enter Room Temperature: ");
        double temp = sc.nextDouble();

        String mode;

        if (season == 'S') {

            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23 && temp <= 28) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }

            System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: " + mode);

        } else if (season == 'W') {

            if (temp < 16) {
                mode = "High Heat";
            } else if (temp >= 16 && temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }

            System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: " + mode);

        } else {
            System.out.println("Invalid Season");
        }

        sc.close();
    }
}