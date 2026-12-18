package ashwin.dsa.p06.hashmap;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/majority-element-ii/
 *
 * Given an integer array of size n, find all elements that appear more than ⌊n / 3⌋ times.
 *
 *
 * Input: nums = [3,2,3]
 * Output: [3]
 *
 * Input: nums = [1,2]
 * Output: [1,2]
 **/
public class P02_MajorityElementTwo {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 2, 3};
        List<Integer> list = majorityElement(nums);
        System.out.println(list);
    }

    public static List<Integer> majorityElement(int[] nums) {

        List<Integer> result = new ArrayList<>();

        int[] candidates = findCandidates(nums);

        int majorityA = candidates[0];
        int majorityB = candidates[1];

        int freqA = countFrequency(nums, majorityA);
        int freqB = countFrequency(nums, majorityB);

        if (freqA > nums.length / 3) {
            result.add(majorityA);
        }

        if (freqB > nums.length / 3) {
            result.add(majorityB);
        }

        return result;
    }

    // Step 1: Find two potential majority candidates
    private static int[] findCandidates(int[] nums) {

        /* Initialize candidates with different extreme integer values.
This prevents both candidates from matching the same element
 before they are assigned actual values from the input array.*/
        int majorityA = Integer.MIN_VALUE;
        int majorityB = Integer.MAX_VALUE;

        int leadA = 0;
        int leadB = 0;

        for (int element : nums) {

            if (element == majorityA) {
                leadA++;
            } else if (element == majorityB) {
                leadB++;
            } else if (leadA == 0) {
                majorityA = element;
                leadA++;
            } else if (leadB == 0) {
                majorityB = element;
                leadB++;
            } else {
                leadA--;
                leadB--;
            }
        }

        return new int[]{majorityA, majorityB};
    }

    // Step 2: Count frequency of a candidate
    private static int countFrequency(int[] nums, int candidate) {

        int count = 0;

        for (int element : nums) {
            if (element == candidate) {
                count++;
            }
        }

        return count;
    }
}
