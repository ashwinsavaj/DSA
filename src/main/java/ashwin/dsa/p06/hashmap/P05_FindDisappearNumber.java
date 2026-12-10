package ashwin.dsa.p06.hashmap;

import java.util.ArrayList;
import java.util.List;

/***
 * https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
 * **/
public class P05_FindDisappearNumber {
    public static void main(String[] args) {
        int[] nums = new int[]{4, 3, 2, 7, 8, 2, 3, 1};
        List<Integer> approch1Result = findDisappearedNumbers1(nums);
        List<Integer> approch2Result = findDisappearedNumbers2(nums);

        System.out.println(approch1Result);
        System.out.println(approch2Result);
    }

    public static List<Integer> findDisappearedNumbers1(int[] nums) {

        int n = nums.length;

        // Track which numbers are present
        boolean[] visited = new boolean[n + 1];

        for (int num : nums) {
            visited[num] = true;
        }

        List<Integer> response = new ArrayList<>();

        // Collect numbers that are not present
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                response.add(i);
            }
        }

        return response;
    }

    public static List<Integer> findDisappearedNumbers2(int[] nums) {
        int n = nums.length;

        for (int idx = 0; idx < nums.length; idx++) {
            int original = nums[idx] % (n + 1);
            nums[original - 1] += (n + 1);
        }

        List<Integer> response = new ArrayList<>();
        for (int idx = 0; idx < nums.length; idx++) {
            int freq = nums[idx] / (n + 1);
            if (freq == 0)
                response.add(idx + 1);
        }
        return response;
    }
}
