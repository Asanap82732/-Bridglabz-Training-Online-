
import java.util.Arrays;

public class left_rotation {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60};
        int k = 2;

        int n = arr.length;
        k = k % n;

        int[] temp = new int[k];

        for (int i = 0; i < k; i++) {
            temp[i] = arr[i];
        }

        for (int i = k; i < n; i++) {
            arr[i - k] = arr[i];
        }

        for (int i = 0; i < k; i++) {
            arr[n - k + i] = temp[i];
        }

        System.out.println(Arrays.toString(arr));
    }
}
