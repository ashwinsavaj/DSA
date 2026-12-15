package ashwin.dsa.p08.array2D;

/***
 * https://www.techiedelight.com/inplace-rotate-matrix-180-degrees/
 *
 * https://www.geeksforgeeks.org/problems/c-matrix-rotation-by-180-degree0745/1
 *
 * time = O(n^2)  ; space = O(1);
 * **/
public class P11_RotateMatricsBy180 {
    public static void main(String[] args) {
        int[][] matrix = new int[][]{{00, 01, 02, 03}, {10, 11, 12, 13}, {20, 21, 22, 23}, {30, 31, 32, 33}};
        reverseRow(matrix);
        reverseCol(matrix);

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[0].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    private static void reverseCol(int[][] matrix) {
        int n = matrix[0].length;
        for (int col = 0; col < n; col++) {
            int left = 0;
            int right = n - 1;

            while (left < right) {
                int temp = matrix[left][col];
                matrix[left][col] = matrix[right][col];
                matrix[right][col] = temp;
                left++;
                right--;
            }
        }
    }

    private static void reverseRow(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            int left = 0;
            int right = matrix.length - 1;

            while (left < right) {
                int temp = matrix[row][left];
                matrix[row][left] = matrix[row][right];
                matrix[row][right] = temp;
                left++;
                right--;
            }
        }
    }
}
