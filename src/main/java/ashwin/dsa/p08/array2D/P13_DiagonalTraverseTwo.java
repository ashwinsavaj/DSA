package ashwin.dsa.p08.array2D;

import java.util.Arrays;

// https://leetcode.com/problems/diagonal-traverse/description/

// time = O(m * n) {quadratic} ; space = O(1);
public class P13_DiagonalTraverseTwo {
    public static void main(String[] args) {
        int[][] mat = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[] res = findDiagonalOrder(mat);
        System.out.println(Arrays.toString(res));
    }

    public static int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[] res = new int[m * n];
        int idx = 0;
        for (int d = 0; d <= m + n - 2; d++) {
            if (d % 2 == 1) {
                int row = (d < n) ? 0 : d - n + 1;
                int col = (d < n) ? d : n - 1;

                while (row < m && col >= 0) {
                    res[idx++] = mat[row][col];

                    row++;
                    col--;
                }
            } else {
                int row = (d < m) ? d : m-1;
                int col = (d < m) ? 0: d - m + 1;

                while (row >=0 && col < n) {
                    res[idx++] = mat[row][col];

                    row--;
                    col++;
                }

            }

        }
        return res;
    }
}
