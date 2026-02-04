package Stack;

import java.util.Stack;

public class Problem2 {
    public static void pushAtBottom(Stack<Integer> st, int x){
        if (st.size() == 0){
            st.push(x);
            return;
        }
        int top = st.pop();
        pushAtBottom(st, x);
        st.push(top);
    }
    public static void reverseMtd(Stack<Integer> st){
        if (st.size() == 1) return;
        int top = st.pop();
        reverseMtd(st);
        pushAtBottom(st, top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);

//        int idx = 2;
//        int x = 7;
//
//        Stack<Integer> rt = new Stack<>();
//        while (st.size() > idx){
//            rt.push(st.pop());
//        }
//
//        // Insertion AT beginning of stack
//        st.push(x);
//        while (rt.size() > 0){
//            st.push(rt.pop());
//        }
//        System.out.println("push the element at the first index \n"+st);



        // Recursive mtd
        reverseMtd(st);
        System.out.println(st);
    }

}
