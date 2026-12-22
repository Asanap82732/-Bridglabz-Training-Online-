
import java.util.ArrayList;

public class PrimeNumbers {
    public static void main(String[] args) {

        ArrayList<Integer> primes = new ArrayList<>();
        int count = 0;

        for (int num = 10; num <= 30; num++) {

            boolean isPrime = true;

            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                primes.add(num);
                count++;
            }
        }

        System.out.println("Primes (10-30): " + primes + "  Count: " + count);
        
    }
}
