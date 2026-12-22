
import java.util.Scanner;

public class Armstrong_no {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a three-digit number: ");
        int num = sc.nextInt();

        int originalNum = num;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;

            sum = sum + (digit * digit * digit);

            num = num / 10;
        }

        if (sum == originalNum) {
            System.out.println(originalNum + " -> Special Match");
        } else {
            System.out.println(originalNum + " -> Regular");
        }

        sc.close();
    }
}
