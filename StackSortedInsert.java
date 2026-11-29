import java.util.ArrayDeque;
import java.util.Deque;

public class StackSortedInsert {

    public static void sortedInsert(Deque<Integer> st, int x) {
        // base case
        if (st.isEmpty()) {
            st.push(x);
            return;
        }
        // finding top value for later insertion of correct element
        int topValue = st.peek();
        if (topValue < x) {
            // if value is greater than top, then pop
            st.pop();
            // rest will be handled by recursion
            sortedInsert(st, x);
            // while returning from recursion, push the popped element
            st.push(topValue);
        } else {
            // if value <= topValue then push and return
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
