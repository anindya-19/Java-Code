import java.util.ArrayDeque;
import java.util.Deque;

public class StackValidParenthesis {
    public static boolean validParenthesis(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                st.push(')');
            } else if (ch == '{') {
                st.push('}');
            } else if (ch == '[') {
                st.push(']');
            } else if (st.isEmpty() || st.pop() != ch) {
                return false;
            }
        }

        return st.isEmpty();
    }

    public static void main(String[] args) {
        String s = "([])";

        IO.println(validParenthesis(s));
    }
}
