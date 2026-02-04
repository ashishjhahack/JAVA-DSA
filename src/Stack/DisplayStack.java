package Stack;

import java.util.Stack;

public class DisplayStack {

    public static void displayRec(Stack<Integer> s){    // Stack is also pass by reference
        if (s.size() == 0){
            return;
        }
        int top = s.pop();
        displayRec(s);
        System.out.print(top+" ");
        s.push(top);
    }

    public static void displayReverseRec(Stack<Integer> s){
        if (s.size() == 0){
            return;
        }
        int top = s.pop();
        System.out.print(top+" ");     // top element is now seperate from others
        displayRec(s);
        s.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);


        // This is a stack mtd in which we use extra space

//        Stack<Integer> rt = new Stack<>();
//        while (st.size() > 0){
//            rt.push(st.pop());
//        }
//        while (rt.size() > 0){
//            int x = rt.pop();
//            System.out.print(x+" ");
//            st.push(x);
//        }
//        System.out.println();
//        System.out.println(st);


        // Now, we use array as a extra space
        int n = st.size();
        int[] arr = new int[n];
        for (int i = n-1; i>= 0; i--){
            arr[i] = st.pop();
        }
        for (int i = 0; i<n; i++){
            System.out.println(arr[i] + " \n");
            st.push(arr[i]);
        }
        System.out.println(st);        // We can do this in linked list too


        // Now, we reverse a stack by Recursive mtd
        displayReverseRec(st);

        System.out.println();
        displayRec(st);
   }
}
