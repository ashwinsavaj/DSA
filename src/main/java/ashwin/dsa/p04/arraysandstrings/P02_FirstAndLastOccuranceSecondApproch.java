package ashwin.dsa.p04.arraysandstrings;

import java.util.Arrays;

public class P02_FirstAndLastOccuranceSecondApproch {
    public static void main(String[] args) {
        int[] arr = {5, 7, 7, 8, 8, 10};
        int target = 8;

        int[] result = searchRange(arr, target);
        System.out.println(Arrays.toString(result));
    }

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
