/*
package ashwin.dsa.p09.binarySearch;

*/
/**
 * https://leetcode.com/problems/guess-number-higher-or-lower/
 * <p>
 * time = O(log n) ; space = O(1) ;
 *
 *//*

public class P04_GuessNumber {

    public int guessNumber(int n) {
        int left = 1;
        int right = n;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (guess(mid) == 0) {
                return mid;
            } else if (guess(mid) == -1) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }
}
*/
