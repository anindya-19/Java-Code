import java.util.ArrayDeque;
import java.util.Deque;

public class StackValidString {
    public static boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            // first a and b should be pushed to stack
            if (ch == 'a' || ch == 'b') {
                st.push(ch);
            } else {
                // we want to check the top two elements of the stack
                if (st.size() < 2) {
                    return false;
                }
                // first check if it is b
                if (st.peek() != 'b') {
                    return false;
                }
                // pop if == 'b'
                st.pop();
                // check if the next element is a
                if (st.peek() != 'a') {
                    return false;
                }
                // pop if == 'a'
                st.pop();
            }
        }
        return st.isEmpty(); // return true if the stack is empty else false
    }

    public static void main(String[] args) {
        IO.println(isValid("abccba"));
    }
}
