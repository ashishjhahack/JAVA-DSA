package Recurssion;

import java.util.Scanner;

public class Program17 {

    static String reverseString(String s, int idx){
        // base case
        if (idx == s.length()) return "";

        // recursive work
        String smallans = reverseString(s, idx+1);

        // Self work
        return smallans + s.charAt(idx);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String rev = reverseString(s, 0);
        if (rev.equals(s)){
            System.out.println( s + "is  Palindrome");
        }
        else {
            System.out.println(s + "is not Palindrome");
        }
    }
}
