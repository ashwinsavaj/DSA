package ashwin.dsa.p04.arraysandstrings;

// https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/description/

// Time complexity: O(N) Space complexity: O(1)

/**
 * Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value.
 *
 * If target is not found in the array, return [-1, -1].
 *
 * You must write an algorithm with O(log n) runtime complexity.
 *
 * Input: nums = [5,7,7,8,8,10], target = 8
 * Output: [3,4]
 * **/

import java.util.Arrays;

public class P02_FirstAndLastOccurance {
    public static void main(String[] args) {
        int[] arr = {5, 7, 7, 8, 8, 10};
        int target = 8;

        int[] result = searchRange(arr, target);
        System.out.println(Arrays.toString(result));
    }

    public static int[] searchRange(int[] arr, int target) {
        int firstIndex = -1;
        int lastIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                lastIndex = i;
                if (firstIndex == -1) {
                    firstIndex = i;
                }

            }
        }
        int[] ans = {firstIndex, lastIndex};
        return ans;
    }
}
