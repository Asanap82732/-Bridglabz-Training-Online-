public class Array {
    public static void main(String[] args) {

        int[] arr1 = {10, 20, 20, 30, 50};
        int[] arr2 = {20, 30, 30, 40, 50};

        int i = 0;
        int j = 0;

        System.out.print("Common elements: ");

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] == arr2[j]) {

                if (i == 0 || arr1[i] != arr1[i - 1]) {
                    System.out.print(arr1[i] + " ");
                }

                i++;
                j++;

            } else if (arr1[i] < arr2[j]) {

                i++;

            } else {

                j++;
            }
        }
    }
}