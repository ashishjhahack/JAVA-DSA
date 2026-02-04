package Stack;

import java.util.Scanner;
import java.util.Stack;

public class Program5 {
    public static int noOfBracketRemove(String str) {
        Stack<Character> st = new Stack<>();
        int unbalancedRight = 0; // Track unmatched ')'

        for (char ch : str.toCharArray()) {
            if (ch == '(') {
                st.push(ch);  // Push '(' onto the stack
            } else if (ch == ')') {
                if (!st.isEmpty() && st.peek() == '(') {
                    st.pop();  // Pop matching '('
                } else {
                    unbalancedRight++;  // Increment for unmatched ')'
                }
            }
        }
        // Total removals needed: unbalanced '(' + unbalanced ')'
        return st.size() + unbalancedRight;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        System.out.println(noOfBracketRemove(str));
    }
}
