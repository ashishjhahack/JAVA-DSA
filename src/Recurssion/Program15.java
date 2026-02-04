package Recurssion;

import java.util.Scanner;

public class Program15 {

    static String removeOccurences(String s, int idx){

        // Base case
        if (idx == s.length()) return "";

        // recursive work
        String smallAns = removeOccurences(s, idx+1);

        char currChar = s.charAt(idx);

        // Self Work
        if (currChar != 'a' && currChar != 'A'){
            return currChar + smallAns;     // d + bcx
        }else {
            return smallAns;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(removeOccurences(s, 0));
    }
}
