package ashwin.dsa.p06.hashmap;

/**
 * https://leetcode.com/problems/first-missing-positive/
 * **/
public class P09_FirstMissingPositive {

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 0};
        System.out.println(firstMissingPositive(nums));

    }

    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;

        for(int i= 0; i< nums.length; i++){
            if(nums[i] < 0 || nums[i] >n){
                nums[i] =0;
            }
        }

        for(int i= 0; i< nums.length; i++){
            int original = nums[i] % (n+1);
            if(original >0){
                nums[original -1] += (n+1);
            }

        }

        for(int i= 0; i< nums.length; i++){
            int freq = nums[i] / (n+1);
            if(freq == 0) return i+1;

        }
        return n+1;
    }
}
