package ashwin.dsa.p07.strings;
/**
 * https://leetcode.com/problems/valid-palindrome/description/
 * **/
public class P03_ValidPalindrome {
    public static void main(String[] args) {
        boolean isPalindrome = isPalindrome("A man, a plan, a canal: Panama");
        System.out.println(isPalindrome);
    }

    public static boolean isAlphaNumeric(char c) {
        if (c >= 'a' && c <= 'z')
            return true;
        if (c >= 'A' && c <= 'Z')
            return true;
        if (c >= '0' && c <= '9')
            return true;
        return false;
    }

    public static boolean isPalindrome(String s) {
        String str = s.toLowerCase();
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (isAlphaNumeric(str.charAt(left)) == false) {
                left++;
                continue;
            }

            if (isAlphaNumeric(str.charAt(right)) == false) {
                right--;
                continue;
            }

            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;

    }
}
