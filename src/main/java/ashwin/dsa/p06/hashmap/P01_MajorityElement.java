package ashwin.dsa.p06.hashmap;

/***
 * https://leetcode.com/problems/majority-element/
 *
 * Given an array nums of size n, return the majority element.
 *
 * The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
 *
 * Input: nums = [3,2,3]
 * Output: 3
 *
 * Input: nums = [2,2,1,1,1,2,2]
 * Output: 2
 * **/
public class P01_MajorityElement {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 2, 1, 1, 1, 2, 2};
        System.out.println(majorityElement(nums));
    }

    public static int majorityElement(int[] nums) {
        int majority = 0;
        int lead = 0;

        for (int element : nums) {
            if (element == majority) {
                lead++;
            } else if (lead == 0) {
                majority = element;
                lead = lead + 1;
            } else {
                lead--;
            }
        }
        return majority;
    }
}
