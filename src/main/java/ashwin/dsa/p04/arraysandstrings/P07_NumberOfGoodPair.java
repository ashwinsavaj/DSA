package ashwin.dsa.p04.arraysandstrings;

// https://leetcode.com/problems/number-of-good-pairs/description/

// Time complexity: O(N^2) Space complexity: O(1)

/**
 * Given an array of integers nums, return the number of good pairs.
 *
 * A pair (i, j) is called good if nums[i] == nums[j] and i < j.
 *
 * Input: nums = [1,2,3,1,1,3]
 * Output: 4
 * Explanation: There are 4 good pairs (0,3), (0,4), (3,4), (2,5) 0-indexed.
 * ***/
public class P07_NumberOfGoodPair {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 1, 3};
        int ans = numIdenticalPairs(arr);
        System.out.println(ans);
    }

    public static int numIdenticalPairs(int[] nums) {
        int count = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }
        }
        return count;
    }
}

