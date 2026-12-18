/*
package ashwin.dsa.p09.binarySearch;

// https://leetcode.com/problems/first-bad-version/description/

// time = O(log n) ; space = O(1) ;
public class P03_FirstBadVersion {
    public static void main(String[] args) {
        int n = 5;

        System.out.println(firstBadVersion(n));
        System.out.println(firstBadVersion2(n));
    }

    // APPROACH : 1
    public static int firstBadVersion(int n) {
        int left = 1, right = n;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (isBadVersion(mid) == false) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }

    // APPROACH : 2

    public static int firstBadVersion2(int n) {
        long left = 1, right = n;

        while (left <= right) {
            long mid = (left + right) / 2;

            if (isBadVersion((int) mid) == false) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return (int) left;
    }
}
*/
