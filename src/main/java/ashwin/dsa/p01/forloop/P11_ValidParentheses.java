package ashwin.dsa.p01.forloop;

public class P11_ValidParentheses {
    public static void main(String[] args) {
        System.out.println(isValid("[()]{}{[()()]()}"));
        System.out.println(isValid("[(])"));
    }

        public static boolean isValid(String s) {
            String prev;
            do {
                prev = s;
                s = s.replace("()", "")
                        .replace("{}", "")
                        .replace("[]", "");
            } while (!s.equals(prev));
            return s.isEmpty();
        }
    }
