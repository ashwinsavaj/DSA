
package ashwin.dsa.p09.binarySearch;

/**
 *
 * https://leetcode.com/problems/search-a-2d-matrix-ii/description/
 *
 * Write an efficient algorithm that searches for a value target in an m x n
 * integer matrix mat. This matrix has the following properties:
 *
 * - Integers in each row are sorted in ascending from left to right.
 * - Integers in each column are sorted in ascending from top to bottom.
 *
 * Example 1:
 * Input: mat = [[1,4,7,11,15],
 *               [2,5,8,12,19],
 *               [3,6,9,16,22],
 *               [10,13,14,17,24],
 *               [18,21,23,26,30]],
 *        target = 5
 * Output: true
 *
 * Explanation: 5 exists in the matrix.
 *
 * Example 2:
 * Input: mat = [[1,4,7,11,15],
 *               [2,5,8,12,19],
 *               [3,6,9,16,22],
 *               [10,13,14,17,24],
 *               [18,21,23,26,30]],
 *        target = 20
 * Output: false
 *
 * Explanation: 20 does not exist in the matrix.
 *
 * Constraints:
 * m == mat.length
 * n == mat[i].length
 * 1 <= n, m <= 300
 * -10^9 <= mat[i][j] <= 10^9
 * All the integers in each row are sorted in ascending order.
 * All the integers in each column are sorted in ascending order.
 * -10^9 <= target <= 10^9
 *
 */

public class P19_SearchA2DMatrixII {

    public static void main(String[] args) {

        int[][] mat1 = {
                {1, 4, 7, 11, 15},
                {2, 5, 8, 12, 19},
                {3, 6, 9, 16, 22},
                {10, 13, 14, 17, 24},
                {18, 21, 23, 26, 30}
        };

        int target1 = 5;
        int target2 = 20;

        System.out.println(searchMatrix(mat1, target1)); // true
        System.out.println(searchMatrix(mat1, target2)); // false
    }

    // Approach: Staircase / Stepwise Search
    // Time Complexity: O(m + n)
    // Space Complexity: O(1)
    public static boolean searchMatrix(int[][] mat, int target) {

        int row = 0, col = mat[0].length - 1;

        // Staircase or stepwise search
        while (row < mat.length && col >= 0) {

            if (mat[row][col] == target) {

                return true; // Search successful

            } else if (mat[row][col] < target) {

                row++; // Discard current row

            } else {

                col--; // Discard current column
            }
        }

        return false; // Search unsuccessful
    }
}
