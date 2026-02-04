package Stack;

import java.util.Scanner;
import java.util.Stack;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();

        System.out.println("Enter the no. of elements:");
        int n = sc.nextInt();

        System.out.println("Enter the elements:");
        for (int i = 1; i<=n; i++){
            int x = sc.nextInt();
            st.push(x);
        }
        System.out.println(st);

        // So, for copy the stack in same order we use our third extra stack
        Stack<Integer> rt = new Stack<>();
        while (st.size()>0){
            rt.push(st.pop());
        }
        System.out.println(rt);

        Stack<Integer> gt = new Stack<>();
        while (rt.size()>0){
            gt.push(rt.pop());
        }
        System.out.println("The copy stack is:\n"+ gt);

        System.out.println(st);   // we have to remember the privious stack is become empty
    }
}
