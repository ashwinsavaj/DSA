package ashwin.dsa.p09.binarySearch;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/find-k-closest-elements/description/
 *
 * Given a sorted integer array arr, two integers k and x, return the k closest integers to x in the array. The result should also be sorted in ascending order.
 *
 * An integer a is closer to x than an integer b if:
 *
 * |a - x| < |b - x|, or
 * |a - x| == |b - x| and a < b
 *
 *Input: arr = [1,1,2,3,4,5], k = 4, x = -1
 *
 * Output: [1,1,2,3]
 * **/
public class P10_FindKClosestElements {
    public static void main(String[] args) {
        int[] arr = new int[]{10, 20, 30, 40, 50};
        int k = 4;
        int x = 30;

        List<Integer> result = findClosestElements(arr,k,x);
        System.out.println(result);

    }
    public static int floor(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                right = mid - 1;
            } else if (arr[mid] < target) {
                left = left + 1;
            } else {
                right = right - 1;
            }
        }
        return right;
    }

    public static List<Integer> findClosestElements(int[] arr, int k, int x) {
        int floor = floor(arr, x); //floor index
        int ceil = floor + 1; //ceil index

        for (int i = 0; i < k; i++) {
            int floorDis = (floor == -1) ? Integer.MAX_VALUE : x - arr[floor];
            int ceilDis = (ceil == arr.length) ? Integer.MAX_VALUE : arr[ceil] - x;

            if (floorDis <= ceilDis) {
                floor--;
            } else {
                ceil++;
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int i = floor + 1; i < ceil; i++) {
            result.add(arr[i]);
        }
        return result;
    }
}
