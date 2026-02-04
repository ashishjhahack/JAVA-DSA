package Stack;

import java.util.Stack;

public class basics {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(4);
        st.push(5);
        st.push(45);
        st.push(23);
        st.push(90);

        // peek
        System.out.println(st.peek());
        System.out.println(st);

        // pop
        st.pop();
        System.out.println(st);

        // Length of the Stack
        System.out.println("The size of Stack is: "+ st.size());

        // for each element using loop
        while (st.size()>2){
            st.pop();
        }
        System.out.println(st.peek());
        System.out.println(st);

        // empty
        System.out.println(st.isEmpty());    // it defines the given Stack is empty or not
    }

}
