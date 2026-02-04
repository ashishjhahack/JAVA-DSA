package Stack;

import java.util.Scanner;
import java.util.Stack;

public class program6 {
    public static boolean validParentheses(String str) {
        Stack<Character> st = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (ch == '(' || ch=='{' || ch == '[') {
                st.push(ch);  // Push '(' onto the stack
            } else {
                if (st.isEmpty()) return false;
                if((ch == ')' && st.peek() != '(') ||
                        (ch == '}' && st.peek() != '{') ||
                        (ch == ']' && st.peek() != '[')){
                    return false;
                }
                st.pop();
            }
        }
        // Total removals needed: unbalanced '(' + unbalanced ')'
        return st.isEmpty();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        System.out.println(validParentheses(str));
    }
}
