package ashwin.dsa.p04.arraysandstrings;

import java.util.ArrayList;

/**
 * https://leetcode.com/problems/sum-of-all-odd-length-subarrays/description/
 *
 * **/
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
