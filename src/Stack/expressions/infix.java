package Stack.expressions;

import java.util.Stack;

public class infix {
    public static void main(String[] args) {
//        String str = "9-5+3*4/6";
        String str = "9-(5+3)*4/6";
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);     // 9
            int ascii = (int)ch;        // 57
            if(ascii>=48 && ascii<=57){         // for character
                val.push(ascii-48);
            }
            else if (op.size() == 0 || ch=='(' || op.peek() == '(') {        // for operator
                op.push(ch);
            }
            else if (ch == ')') {
                while (op.peek()!='('){
                    // work
                    int v2 = val.pop();
                    int v1 = val.pop();
                    if(op.peek()=='-') val.push(v1-v2);
                    if(op.peek()=='+') val.push(v1+v2);
                    if(op.peek()=='*') val.push(v1*v2);
                    if(op.peek()=='/') val.push(v1/v2);
                    op.pop();
                }
                op.pop();    // '(' remove it
            }
            else {
                if (ch == '+' || ch == '-'){
                    // work
                    int v2 = val.pop();
                    int v1 = val.pop();
                    if(op.peek()=='-') val.push(v1-v2);
                    if(op.peek()=='+') val.push(v1+v2);
                    if(op.peek()=='*') val.push(v1*v2);
                    if(op.peek()=='/') val.push(v1/v2);
                    op.pop();
                    // push
                    op.push(ch);
                }
                if(ch=='*' || ch=='/'){
                    if (op.peek()=='*' || op.peek()=='/'){
                        // work
                        int v2 = val.pop();
                        int v1 = val.pop();
                        if(op.peek()=='*') val.push(v1*v2);
                        if(op.peek()=='/') val.push(v1/v2);
                        op.pop();
                        // push
                        op.push(ch);
                    }
                    else op.push(ch);
                }
            }
        }
        // for val stack size --> 1
        while (val.size()>1){
            int v2 = val.pop();
            int v1 = val.pop();
            if(op.peek()=='-') val.push(v1-v2);
            if(op.peek()=='+') val.push(v1+v2);
            if(op.peek()=='*') val.push(v1*v2);
            if(op.peek()=='/') val.push(v1/v2);
            op.pop();
        }
        System.out.println(val.peek());
    }
}
