package ashwin.dsa.p07.strings;

public class P09_ValidPanGram {
    public static void main(String[] args) {
        String sentence = "thequickbrownfoxjumpsoverthelazydog";
        System.out.println(checkIfPangram(sentence));
    }

    public static boolean checkIfPangram(String sentence) {
        int[] letterFreq = new int[26];

        for (int i = 'a'; i <= 'z'; i++) {
            letterFreq[i - 'a']++;
        }

        for (char ch : sentence.toCharArray()) {
            letterFreq[ch - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (letterFreq[i] == 1) {
                return false;
            }
        }
        return true;
    }
}


/**
 *
 * SHORT SOLUTION OF THIS PROBLEM
 * <p>
 * public boolean checkIfPangram(String sentence) {
 * for(char c = 'a'; c <= 'z'; c++) {
 * if(sentence.indexOf(c) == -1)
 * return false;
 * }
 * return true;
 * }
 *
 *
 *
 *
 */