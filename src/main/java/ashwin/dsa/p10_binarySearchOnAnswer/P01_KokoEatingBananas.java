
package ashwin.dsa.p10_binarySearchOnAnswer;

/**
 *
 * LeetCode 875:
 * https://leetcode.com/problems/koko-eating-bananas/description/
 *
 * Koko loves to eat bananas. There are n piles of bananas, the ith pile
 * has piles[i] bananas.
 *
 * The guards have gone and will come back in h hours.
 *
 * Koko can decide her bananas-per-hour eating speed of k.
 * Each hour, she chooses some pile of bananas and eats k bananas from that pile.
 *
 * If the pile has less than k bananas, she eats all of them instead
 * and will not eat any more bananas during that hour.
 *
 * Koko likes to eat slowly but still wants to finish eating all the bananas
 * before the guards return.
 *
 * Return the minimum integer k such that she can eat all the bananas
 * within h hours.
 *
 * Example 1:
 * Input: piles = [3,6,7,11], h = 8
 * Output: 4
 *
 * Example 2:
 * Input: piles = [30,11,23,4,20], h = 5
 * Output: 30
 *
 * Example 3:
 * Input: piles = [30,11,23,4,20], h = 6
 * Output: 23
 *
 * Constraints:
 * 1 <= piles.length <= 10^4
 * piles.length <= h <= 10^9
 * 1 <= piles[i] <= 10^9
 *
 */

public class P01_KokoEatingBananas {

    public static void main(String[] args) {

        int[] piles1 = {3, 6, 7, 11};
        int h1 = 8;

        int[] piles2 = {30, 11, 23, 4, 20};
        int h2 = 5;

        int[] piles3 = {30, 11, 23, 4, 20};
        int h3 = 6;

        // Approach 1: Linear Search
        LinearSearch linearSearch = new LinearSearch();

        System.out.println(linearSearch.minEatingSpeed(piles1, h1)); // 4
        System.out.println(linearSearch.minEatingSpeed(piles2, h2)); // 30
        System.out.println(linearSearch.minEatingSpeed(piles3, h3)); // 23

        // Approach 2: Binary Search
        BinarySearch binarySearch = new BinarySearch();

        System.out.println(binarySearch.minEatingSpeed(piles1, h1)); // 4
        System.out.println(binarySearch.minEatingSpeed(piles2, h2)); // 30
        System.out.println(binarySearch.minEatingSpeed(piles3, h3)); // 23
    }
}

// ---------------------------------------------------------
// Approach 1: Linear Search on Answer
// ---------------------------------------------------------

class LinearSearch {

    // Time Complexity: O(N)
    // Space Complexity: O(1)
    public boolean isPossible(int[] piles, long speed, long totalHours) {

        long hoursRequired = 0;

        for (int bananas : piles) {

            hoursRequired += bananas / speed;

            if (bananas % speed != 0) {
                hoursRequired++;
            }

            if (hoursRequired > totalHours) {
                return false;
            }
        }

        return hoursRequired <= totalHours;
    }

    // Time Complexity: O(N)
    // Space Complexity: O(1)
    public long maxInArray(int[] piles) {

        int max = 0;

        for (int bananas : piles) {
            max = Math.max(max, bananas);
        }

        return max;
    }

    // Time Complexity: O(N * Max)
    // Space Complexity: O(1)
    public int minEatingSpeed(int[] piles, int totalHours) {

        long max = maxInArray(piles);

        for (long speed = 1; speed <= max; speed++) {

            if (isPossible(piles, speed, totalHours)) {
                return (int) speed;
            }
        }

        return (int) max;
    }
}

// ---------------------------------------------------------
// Approach 2: Binary Search on Answer
// ---------------------------------------------------------

class BinarySearch {

    // Time Complexity: O(N)
    // Space Complexity: O(1)
    public boolean isPossible(int[] piles, long speed, long totalHours) {

        long hoursRequired = 0;

        for (int bananas : piles) {

            hoursRequired += bananas / speed;

            if (bananas % speed != 0) {
                hoursRequired++;
            }

            if (hoursRequired > totalHours) {
                return false;
            }
        }

        return hoursRequired <= totalHours;
    }

    // Time Complexity: O(N)
    // Space Complexity: O(1)
    public long maxInArray(int[] piles) {

        int max = 0;

        for (int bananas : piles) {
            max = Math.max(max, bananas);
        }

        return max;
    }

    // Time Complexity: O(N * log(Max))
    // Space Complexity: O(1)
    public int minEatingSpeed(int[] piles, int totalHours) {

        long left = 1;
        long right = maxInArray(piles);

        while (left <= right) {

            long mid = left + (right - left) / 2;

            if (isPossible(piles, mid, totalHours)) {

                // True region: Try smaller eating speed
                right = mid - 1;

            } else {

                // False region: Increase eating speed
                left = mid + 1;
            }
        }

        return (int) left;
    }
}
