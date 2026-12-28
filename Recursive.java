public class Recursive{

    static int findSum(int[] arr, int index) {

        // Base condition
        if (index == arr.length) {
            return 0;
        }

        // Recursive call
        return arr[index] + findSum(arr, index + 1);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        int sum = findSum(arr, 0);

        System.out.println("Sum of array elements: " + sum);
    }
}