package ashwin.dsa.p05.prefix;

/**
 *
 *  https://leetcode.com/problems/find-the-highest-altitude/
 * **/
public class P02_HighestAltitude {
    public static void main(String[] args) {
        int[] gain = new int[]{-5, 1, 5, 0, -7};
        int result = largestAltitude(gain);
        System.out.println(result);
    }

    public static int largestAltitude(int[] gain) {
        int answer = 0, altitude = 0;

        for(int ele : gain){
            altitude = altitude + ele;
            answer = Math.max(altitude, answer);
        }
        return answer;
    }
}
