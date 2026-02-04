package Stack;

import java.util.Stack;

public class Program8 {
    public static void nextGreaterElement(int[] arr){
        int n = arr.length;
        int[] res = new int[n];
        for (int i = 0; i<n; i++){
            res[i] = -1;
            for (int j=i+1; j<n; j++){
                if (arr[j] > arr[i]){
                    res[i] = arr[j];
                    break;
                }
            }
        }
        for (int i = 0; i<n; i++){
            System.out.print(res[i] + " ");
        }
    }

    public static int[] mtdByStack(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int[] res = new int[n];  // To store results

        // Initialize the last element's next greater element as -1
        res[n - 1] = -1;
        st.push(arr[n - 1]);

        // Iterate from second-last to the first element
        for (int i = n - 2; i >= 0; i--) {
            // Pop elements from stack until finding a greater element or it's empty
            while (!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }
            // If stack becomes empty, no greater element exists
            if (st.isEmpty()) {
                res[i] = -1;
            } else {
                res[i] = st.peek();  // Top of stack is the next greater element
            }
            // Push the current element to stack
            st.push(arr[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1,3,2,1,8,6,3,4};

        System.out.println("Method 1 by array");
        nextGreaterElement(arr);
        System.out.println();

        System.out.println("Method 2 by stack");
        int[] res = mtdByStack(arr);
        for (int i = 0; i<arr.length; i++){
            System.out.print(res[i] + " ");
        }
    }
}
