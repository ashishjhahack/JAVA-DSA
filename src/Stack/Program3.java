package Stack;

import java.util.Stack;

public class Program3 {

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(4);
        st.push(5);
        st.push(45);
        st.push(23);
        st.push(90);
        System.out.println(st);

        // Delete from bottom of the index
        int idx = 1;
        Stack<Integer> rt = new Stack<>();
        while (st.size()>idx){
            rt.push(st.pop());
        }

        st.pop();

        while (rt.size() > 0){
            st.push(rt.pop());
        }
        System.out.println(st);
    }
}
