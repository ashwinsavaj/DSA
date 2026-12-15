package ashwin.dsa.p08.array2D;

/***
 * https://leetcode.com/problems/diagonal-traverse-ii/description/
 *
 * **/
public class P12_DiagonalTraverse {
    public static void main(String args[]) {
        int[][] mat = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int m = mat.length, n = mat[0].length;

        for (int d = 0; d <= m + n - 2; d++) {
            int row = (d < n) ? 0 : d - n + 1;
            int col = (d < n) ? d : n - 1;

            while (row < m && col >= 0) {
                System.out.print(mat[row][col] + " ");
                row++;
                col--;
            }
        }
    }
}
