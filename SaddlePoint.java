public class SaddlePoint {
    public static void main(String[] args) {

        int[][] matrix = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int rows = 3;
        int cols = 3;
        boolean found = false;

        for (int i = 0; i < rows; i++) {

            int min = matrix[i][0];
            int colIndex = 0;

            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                    colIndex = j;
                }
            }

            boolean isSaddle = true;

            for (int k = 0; k < rows; k++) {
                if (matrix[k][colIndex] > min) {
                    isSaddle = false;
                    break;
                }
            }

            if (isSaddle) {
                System.out.println("Saddle Point " + min +
                        " at (Row " + (i + 1) +
                        ", Col " + (colIndex + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}