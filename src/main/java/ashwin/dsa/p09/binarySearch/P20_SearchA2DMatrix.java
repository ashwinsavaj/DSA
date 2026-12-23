
package ashwin.dsa.p09.binarySearch;

/**
 *
 * https://leetcode.com/problems/search-a-2d-matrix/description/
 *
 * You are given an m x n integer matrix mat with the following two properties:
 *
 * - Each row is sorted in non-decreasing order.
 * - The first integer of each row is greater than the last integer
 *   of the previous row.
 *
 * Given an integer target, return true if target is in mat or false otherwise.
 *
 * You must write a solution in O(log(m * n)) time complexity.
 *
 * Example 1:
 * Input: mat = [[1,3,5,7],
 *               [10,11,16,20],
 *               [23,30,34,60]],
 *        target = 3
 * Output: true
 *
 * Explanation: 3 is present in the matrix.
 *
 * Example 2:
 * Input: mat = [[1,3,5,7],
 *               [10,11,16,20],
 *               [23,30,34,60]],
 *        target = 13
 * Output: false
 *
 * Explanation: 13 is not present in the matrix.
 *
 * Constraints:
 * m == mat.length
 * n == mat[i].length
 * 1 <= m, n <= 100
 * -10^4 <= mat[i][j], target <= 10^4
 *
 */

public class P20_SearchA2DMatrix {

    public static void main(String[] args) {

        int[][] mat1 = {
                {1, 3, 5, 7},
                {10, 11, 16, 20},
                {23, 30, 34, 60}
        };

        int target1 = 3;
        int target2 = 13;

        System.out.println(searchMatrix(mat1, target1)); // true
        System.out.println(searchMatrix(mat1, target2)); // false
    }

    // Binary Search on a 2D Matrix
    // Time Complexity: O(log(m * n))
    // Space Complexity: O(1)
    public static boolean searchMatrix(int[][] mat, int target) {

        int rows = mat.length, cols = mat[0].length;

        int left = 0, right = rows * cols - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            // Convert 1D index into 2D row and column
            int row = mid / cols;
            int col = mid % cols;

            if (mat[row][col] == target) {

                return true;

            } else if (mat[row][col] < target) {

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }

        return false;
    }
}
