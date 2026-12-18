package ashwin.dsa.p04.arraysandstrings;

import java.util.ArrayList;

/**
 * https://leetcode.com/problems/sum-of-all-odd-length-subarrays/description/
 * <p>
 * Given an array of positive integers arr, return the sum of all possible odd-length subarrays of arr.
 * <p>
 * A subarray is a contiguous subsequence of the array.
 * <p>
 * Input: arr = [1,4,2,5,3]
 * Output: 58
 * Explanation: The odd-length subarrays of arr and their sums are:
 * [1] = 1
 * [4] = 4
 * [2] = 2
 * [5] = 5
 * [3] = 3
 * [1,4,2] = 7
 * [4,2,5] = 11
 * [2,5,3] = 10
 * [1,4,2,5,3] = 15
 * If we add all these together we get 1 + 4 + 2 + 5 + 3 + 7 + 11 + 10 + 15 = 58
 *
 *
 **/
public class P08_SumOfOddLength {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 4, 2, 5, 3};
        int result = sumOddLengthSubarrays(arr);
        System.out.println(result);
    }

    public static int sumOddLengthSubarrays(int[] arr) {
        int answer = 0;
        for (int left = 0; left < arr.length; left++) {
            int sum = 0;
            ArrayList<Integer> subarray = new ArrayList<>();
            for (int right = left; right < arr.length; right++) {
                sum += arr[right];
                if ((right - left + 1) % 2 == 1) {
                    answer += sum;
                }

            }
        }
        return answer;
    }
}
