package ashwin.dsa.p09.binarySearch;

import java.util.Arrays;

/**
 *
 *
 * https://leetcode.com/problems/heaters/description/
 * <p>
 * <p>
 * Winter is coming! During the contest, your first job is to design a standard heater with a fixed warm radius to warm all the houses.
 * <p>
 * Every house can be warmed, as long as the house is within the heater's warm radius range.
 * <p>
 * Given the positions of houses and heaters on a horizontal line, return the minimum radius standard of heaters so that those heaters could cover all houses.
 * <p>
 * Notice that all the heaters follow your radius standard, and the warm radius will be the same.
 * <p>
 * <p>
 * Input: houses = [1,2,3], heaters = [2]
 * Output: 1
 * Explanation: The only heater was placed in the position 2, and if we use the radius 1 standard, then all the houses can be warmed.
 * <p>
 * Input: houses = [1,2,3,4], heaters = [1,4]
 * Output: 1
 * Explanation: The two heaters were placed at positions 1 and 4. We need to use a radius 1 standard, then all the houses can be warmed.
 *
 */
public class P11_Heater {
    public static void main(String[] args) {
        int[] houses = new int[]{1, 2, 3};
        int[] heaters = new int[]{2};
        System.out.println(findRadius(houses, heaters));
    }

    public static int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);
        int minRadius = 0;
        for (int house : houses) {
            int radius = findClosest(heaters, house);
            minRadius = Math.max(minRadius, radius);
        }
        return minRadius;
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

    public static int findClosest(int[] heater, int house) {
        int floor = floor(heater, house);
        int ceil = floor + 1;

        int floorDis = (floor == -1) ? Integer.MAX_VALUE : house - heater[floor];
        int ceilDis = (ceil == heater.length) ? Integer.MAX_VALUE : heater[ceil] - house;
        return Math.min(floorDis, ceilDis);

    }
}
