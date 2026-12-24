
package ashwin.dsa.p09.binarySearch;

/**
 *
 * https://practice.geeksforgeeks.org/problems/row-with-max-1s0023/1
 *
 * Given a boolean 2D array of size n x m, where each row is sorted.
 * The task is to find the index of the row with the maximum number of 1s.
 *
 * Note:
 * - If two rows have the same number of 1s, return the index of the
 *   first row with the maximum number of 1s.
 * - If no 1 exists in the matrix, return -1.
 *
 * Example 1:
 *
 * Input:
 * arr = [[0, 1, 1, 1],
 *        [0, 0, 1, 1],
 *        [1, 1, 1, 1],
 *        [0, 0, 0, 0]]
 *
 * Output: 2
 *
 * Explanation:
 * Row 2 has the maximum number of 1s (4).
 *
 * Example 2:
 *
 * Input:
 * arr = [[0, 0],
 *        [1, 1]]
 *
 * Output: 1
 *
 * Explanation:
 * Row 1 has the maximum number of 1s (2).
 *
 * Constraints:
 * 1 <= n, m <= 10^3
 * 0 <= arr[i][j] <= 1
 *
 */

public class P22_RowWithMax1s {

    public static void main(String[] args) {

        int[][] arr1 = {
                {0, 1, 1, 1},
                {0, 0, 1, 1},
                {1, 1, 1, 1},
                {0, 0, 0, 0}
        };

        int[][] arr2 = {
                {0, 0},
                {1, 1}
        };

        int[][] arr3 = {
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        };

        System.out.println(rowWithMax1s(arr1, 4, 4)); // 2
        System.out.println(rowWithMax1s(arr2, 2, 2)); // 1
        System.out.println(rowWithMax1s(arr3, 3, 3)); // -1
    }

    // Binary Search: Find the first occurrence of 1 in a row
    // Time Complexity: O(log m)
    // Space Complexity: O(1)
    public static int binarySearch(int[][] arr, int row, int left, int right) {

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[row][mid] == 0) {

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }

        return left;
    }

    // Approach: Optimized Binary Search
    // Time Complexity: O(n * log m)
    // Space Complexity: O(1)
    public static int rowWithMax1s(int[][] arr, int rows, int cols) {

        int right = cols - 1;
        int ans = -1;

        for (int row = 0; row < rows; row++) {

            int mid = binarySearch(arr, row, 0, right);

            if (mid <= right) {

                ans = row;

                // Search only for a better answer in subsequent rows
                right = mid - 1;
            }
        }

        return ans;
    }
}
