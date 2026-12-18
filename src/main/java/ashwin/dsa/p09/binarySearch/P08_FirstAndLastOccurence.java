package ashwin.dsa.p09.binarySearch;

// https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/

// time = O(2logn) ; space = O(1);
public class P08_FirstAndLastOccurence {
    public static void main(String[] args) {
        int[] nums = new int[]{5, 7, 7, 8, 8, 10};
        int target = 8;
        int[] result = searchRange(nums, target); // O/P : [3,4
    }
    /*
    *
    * NOTE: WE CANNOT FIND BOTH THE OCCURENCE USING SINGLE LOOP.I MEAN WE HAVE TO USE TWO METHOD HERE OTHERWISE WE CANNOT DO IT USING BINARY SEARCH.
    *
    * */
    public static int[] searchRange(int[] arr, int target) {
        int left = 0;
        int right = arr.length -1;

        int firstElement = findFirst(arr,target);
        int lastElement =  findLast(arr,target);

        return new int[] {firstElement, lastElement};
    }

    public static int findFirst(int[] arr, int target){
        int left = 0;
        int right = arr.length -1;
        int ans = -1;
        while (left <= right){
            int mid = left + (right -left)/2;

            if(arr[mid] == target){
                ans = mid;
                right = mid -1;
            } else if (arr[mid] < target){
                left = mid +1;
            }else {
                right = mid -1;
            }
        }
        return ans;
    }

    public static int findLast(int[] arr, int target){
        int left = 0;
        int right = arr.length -1;
        int ans = -1;
        while (left <= right){
            int mid = left + (right -left)/2;

            if(arr[mid] == target){
                ans = mid;
                left = mid +1;
            } else if (arr[mid] < target){
                left = mid +1;
            }else {
                right = mid -1;
            }
        }
        return ans;
    }
}
