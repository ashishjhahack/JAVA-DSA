package LoopsQuestionJava;

import java.util.Scanner;

public class AlphabetCaseCheck {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char ch = in.next().trim().charAt(0);

        if (ch >= 'a' && ch <= 'z'){
            System.out.println("This is a Lowercase Letter");
        }else {
            System.out.println("This is a Uppercase Letter");
        }
    }
}
