package ashwin.dsa.p08.array2D;

/**
 * https://leetcode.com/problems/rotate-image/
 * <p>
 * time = O(n^2) ; space = O(1);
 *
 */
public class P10_RotateMatrix {
    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        rotate(matrix);
    }

    public static void swap(int[][] mat, int r1, int c1, int r2, int c2) {
        int temp = mat[r1][c1];
        mat[r1][c1] = mat[r2][c2];
        mat[r2][c2] = temp;
    }

    // rows -> columns, columns -> rows
    public static void transpose(int[][] mat, int n) {
        // run loop only in upper right triangle
        for (int row = 0; row < n; row++) {
            for (int col = row; col < n; col++) {
                // Swapping values at (row, col) with (col, row)
                swap(mat, row, col, col, row);
            }
        }
    }

    // reverse each row by using two pointer technique
    public static void reverseRows(int[][] mat, int n) {
        for (int row = 0; row < n; row++) {
            int left = 0, right = n - 1;
            while (left < right) {
                // swapping values at (row, left) with (row, right)
                swap(mat, row, left, row, right);
                left++;
                right--;
            }
        }
    }

    public static void rotate(int[][] mat) {
        int n = mat.length;
        transpose(mat, n);
        reverseRows(mat, n);
    }
}
