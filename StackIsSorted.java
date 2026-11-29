import java.util.ArrayDeque;
import java.util.Deque;

public class StackIsSorted {
    // checks if a stack is sorted or not in ascending order
    public static boolean checkSorted(Deque<Integer> st) {

        if (st.size() <= 1) {
            return true;
        }
        int prevElement = st.peek();
        st.pop();
        int nextElement = st.peek();
        // first case will be solved by us
        boolean firstCaseAns = (prevElement <= nextElement);

        // rest cases will be solved by recursion
        boolean recursionAns = checkSorted(st);

        // reinserting the popped element
        st.push(prevElement);
        // final ans for the question
        boolean finalAns = firstCaseAns && recursionAns;

        return finalAns;
    }

    public static void main(String[] args) {
        Deque<Integer> st = new ArrayDeque<>();
        st.push(5);
        st.push(4);
        st.push(3);
        st.push(3);
        st.push(3);

        IO.println(checkSorted(st));
    }
}
