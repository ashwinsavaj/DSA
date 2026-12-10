package ashwin.dsa.p06.hashmap;

/***
 * https://leetcode.com/problems/majority-element/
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
