
package ashwin.dsa.p09.binarySearch;

/**
 *
 * https://www.geeksforgeeks.org/problems/count-zeros-in-a-sorted-matrix/1
 *
 * Given a N x N matrix where each row and column is sorted in
 * non-decreasing order, count the total number of zeros present
 * in the matrix.
 *
 * Examples:
 *
 * Input:
 * mat = [[0, 0, 0],
 *        [0, 0, 1],
 *        [0, 1, 1]]
 *
 * Output: 6
 *
 * Explanation:
 * There are 6 zeroes in the given matrix.
 *
 * Input:
 * mat = [[0, 0],
 *        [1, 1]]
 *
 * Output: 2
 *
 * Explanation:
 * There are 2 zeroes in the given matrix.
 *
 * Expected Time Complexity: O(N)
 * Expected Auxiliary Space: O(1)
 *
 * Constraints:
 * 1 <= N <= 10^3
 * 0 <= mat[i][j] <= 1
 *
 */

public class P21_CountZerosInSortedMatrix {

    public static void main(String[] args) {

        int[][] mat1 = {
                {0, 0, 0},
                {0, 0, 1},
                {0, 1, 1}
        };

        int[][] mat2 = {
                {0, 0},
                {1, 1}
        };

        System.out.println(countZeros(mat1)); // 6
        System.out.println(countZeros(mat2)); // 2
    }

    // Approach: Two Pointers / Staircase Search
    // Time Complexity: O(N)
    // Space Complexity: O(1)
    public static int countZeros(int[][] mat) {

        int zeros = 0;
        int row = 0;
        int col = mat[0].length - 1;

        while (col >= 0 && row < mat.length) {

            if (mat[row][col] == 0) {

                row++;
                zeros += (col + 1);

            } else {

                col--;
            }
        }

        return zeros;
    }
}
