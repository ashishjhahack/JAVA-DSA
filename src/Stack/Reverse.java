package Stack;

import java.util.Stack;

public class Reverse {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);

        // revers order
        Stack<Integer> rt = new Stack<>();
        while (st.size() >0 ){
//            int x = st.peek();     // First axis the element form "st"
//            rt.push(x);            // Then push
//            st.pop();              // Then remove from first stack "st"

               //OR

            rt.push(st.pop());     // This is also valid
        }
        System.out.println(rt);
    }
}
