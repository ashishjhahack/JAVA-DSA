package Strings;

import java.util.Scanner;

public class Program3 {
    static void toggleElement(StringBuilder str){
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);

            int ascii = (int)ch;
            if(ascii >= 65 && ascii < 97){
                ascii = ascii + 32;
                char dh = (char)ascii;
                str.setCharAt(i, dh);
            }
            else if (ascii >= 97 && ascii <= 122) {
                ascii = ascii -32;
                char dh = (char)ascii;
                str.setCharAt(i, dh);
            }
            else{
                System.out.println("Enter the correct element");
                return;
            }
        }
        System.out.println("Toggle the element "+str);
    }
    public static void main(String[] args) {
        // In String builder
        Scanner sc = new Scanner(System.in);
        StringBuilder str = new StringBuilder(sc.nextLine());
//        System.out.println(str);

        // toggle
//        for (int i = 0; i<str.length(); i++) {
//            // first check --> the alphabet is small or Capital
//
//            boolean flag = true;   // true --> capital
//            char ch = str.charAt(i);  // suppose we have,  A
//            if (ch < 65) continue;
//            if (ch == ' ') continue;
//            int ascii = (int)ch;    // 65
//            if (ascii >= 97) flag = false;   // small
//            if (flag == true){    // capital
//                ascii = ascii + 32;
//                char dh = (char) ascii;    // a
//                str.setCharAt(i, dh);
//            }
//            else {
//                ascii -= 32;
//                char dh = (char) ascii;
//                str.setCharAt(i, dh);
//            }
//        }
//        System.out.print(str);
//        System.out.println();


        // This is my method
        toggleElement(str);
    }
}
