import java.util.ArrayDeque;
import java.util.Deque;

public class StackSortedInsert {

    public static void sortedInsert(Deque<Integer> st, int x) {
        if (st.isEmpty()) {
            st.push(x);
            return;
        }

        int topValue = st.peek();
        if (topValue < x) {
            st.pop();
            sortedInsert(st, x);
            st.push(topValue);
        } else {
            st.push(x);
            return;
        }
    }

    public static void main(String[] args) {
        Deque<Integer> st = new ArrayDeque<>();
        st.push(5);
        st.push(4);
        st.push(2);
        st.push(1);
        IO.println("The stack before insertion: " + st);
        sortedInsert(st, 6);
        IO.println("The stack after insertion: " + st);
    }
}
