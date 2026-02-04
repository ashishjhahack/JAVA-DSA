package Recurssion;

import java.util.Scanner;

public class Practice8String {

    static void reverseString(String s, int idx){
        int n = s.length();

        if (idx == n){
            System.out.println(" ");
            return;
        }

        reverseString(s, idx+1);
        System.out.print(s.charAt(idx));


    }

    static String removeOcurrence(String s, int idx){
        int n = s.length();
        // base case
        if (idx == n) return " ";

        // recursive work
        String smallAns = removeOcurrence(s, idx +1);

        // self work
        char currchar = s.charAt(idx);
        if (currchar != 'a'){
            return currchar+smallAns;
        }
        else {
            return smallAns;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

//        System.out.println(removeOcurrence(s, 0));
        reverseString(s, 0);
    }
}
