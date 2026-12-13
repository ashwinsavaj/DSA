package ashwin.dsa.p07.strings;

public class P12_AllSubStrings {
    // Approach 1:

    static void printSubstrings(String str) {
        for(int start = 0; start < str.length(); start++){
            for(int end = start; end < str.length(); end++){
                for(int idx = start; idx <= end; idx++){
                    System.out.print(str.charAt(idx));
                }
                System.out.println();
            }
        }
    }

    // Approach 2: In-built function

    static void printSubstrings2(String str) {
        for(int start = 0; start < str.length(); start++){
            for(int end = start; end < str.length(); end++){
                System.out.println(str.substring(start, end + 1));
            }
        }
    }

    public static void main(String args[]) {
        String input = "code";
        printSubstrings(input);
    }
}
