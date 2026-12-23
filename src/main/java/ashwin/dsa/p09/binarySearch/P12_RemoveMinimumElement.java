package ashwin.dsa.p09.binarySearch;

import java.util.Arrays;


/**
 *
 * // https://practice.geeksforgeeks.org/problems/remove-minimum-elements4612/1
 *
 *
 *
 * Given an integer array arr[], find the minimum removals required such that twice the minimum in the array is greater than or equal to the maximum in the array.
 *
 * Input: arr[] = [4, 5, 100, 9, 10, 11, 12, 15, 200]
 * Output: 4
 * Explanation: In the given array 4 elements 4, 5, 200 and 100 are removed from the array to make the array such that 2*minimum >= max (2*9 > 15).
 *
 * Input: arr[] = [4, 7, 5, 6]
 * Output: 0
 * Explanation: We don't need to remove any element as  4*2 > 7 (Note that min = 4, max = 7).
 *
 * time = O(nlogn) ; space = O(1);
 * **/
public class P12_RemoveMinimumElement {
    public static void main(String[] args) {
        int[] arr = {4, 5, 100, 9, 10, 11, 12, 15, 200};
        int result = minRemoval(arr, arr.length);
        System.out.println(result);
    }

    public static int findFloor(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                right = mid - 1;

            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return right;
    }

    static int minRemoval(int arr[], int n) {
        Arrays.sort(arr);

        int minRemovals = n;
        for (int min = 0; min < n; min++) {
            int max = findFloor(arr, 2 * arr[min] + 1);
            int removals = n - (max - min + 1);
            minRemovals = Math.min(removals, minRemovals);
        }

        return minRemovals;
    }
}
