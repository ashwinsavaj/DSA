package ashwin.dsa.p08.array2D;

import java.util.Arrays;

/***
 * https://leetcode.com/problems/convert-1d-array-into-2d-array/
 * **/
public class P03_Construct2DArray {
    public static void main(String[] args) {
        int[] original = new int[]{1, 2, 3};
        int m = 1;
        int n = 3;
        int[][] result = construct2DArray2(original,m,n);

    }

    // APPROACH : 1
    public int[][] construct2DArray1(int[] original, int m, int n) {
        if (m * n != original.length)
            return new int[0][0];
        int[][] mat = new int[m][n];

        int idx = 0;
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                mat[row][col] = original[idx++];
            }
        }
        return mat;
    }

    // Approach : 2
    public static int[][] construct2DArray2(int[] original, int m, int n) {
        if (m * n != original.length)
            return new int[0][0];

        int[][] mat = new int[m][n];

        for (int idx = 0; idx < original.length; idx++) {
            int row = idx / n;
            int col = idx % n;
            mat[row][col] = original[idx];
        }
        return mat;
    }
}
