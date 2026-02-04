package Recurssion;

import java.util.Scanner;

public class program16 {

    static void reverseStringIterationMtd(String s){
        String reverse = "";
        for (int i = 0; i<s.length(); i++) {
            char ch = s.charAt(i);
            reverse = ch + reverse;
        }
        System.out.print(reverse);
    }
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
        System.out.println("Recursive mtd");
        System.out.println(reverseString(s, 0));

        System.out.println("Iterative mtd");
        reverseStringIterationMtd(s);
    }
}
