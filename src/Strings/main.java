package Strings;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     //   String s = sc.next();     // print only one character
        String s = sc.nextLine();    // print all character
        System.out.println(s);

        char ch = s.charAt(0);
        System.out.println(ch);

        for (int i = 0; i< s.length(); i++){
            System.out.print(s.charAt(i));
        }
        System.out.println();

        // Cutting the string
        System.out.println(s.substring(2, 4));


    }
}
