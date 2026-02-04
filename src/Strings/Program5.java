package Strings;

import Arrays.string;

public class Program5 {

    public static void main(String[] args) {
        String str = "Hello I am a Cristiano Ronaldo";
        String ans = "";
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            if (ch != ' '){
                sb.append(ch);
            }
            else {   // ch == ' '
                sb.reverse();
                ans += sb;
                ans += " ";
                sb = new StringBuilder("");
            }
        }
        System.out.println(sb);    /*This is happend b/c after Ronaldo there is no space present. So, this will not
                                    able to reverse */
        sb.reverse();
        ans += sb;
        System.out.println(ans);   // but in this ronaldo will be not print and reverse
    }
}
