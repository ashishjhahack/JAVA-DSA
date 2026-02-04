package Recurssion;

import java.util.Scanner;

public class Program17Method2 {

    static boolean checkPalindrome(String s, int l, int r){
        // Base case
        if (l>= r){
            return true;
        }

        return (s.charAt(l) == s.charAt(r) && checkPalindrome(s, l+1, r-1));

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(checkPalindrome(s, 0, s.length()-1));
    }
}
