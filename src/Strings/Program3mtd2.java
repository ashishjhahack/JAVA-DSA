package Strings;

import java.util.Scanner;

public class Program3mtd2 {
    public static void main(String[] args) {
        String str = "PhYsiCS";
        // stringBuilder sb = new StringBuilder(str);    //this is a also method

        for (int i = 0; i<str.length(); i++){
            boolean flag = true;    // true --> capital
            char ch = str.charAt(i);  // suppose we have,  A
            if (ch < 65) continue;
            if (ch == ' ') continue;
            int ascii = (int)ch;    // 65
            if (ascii >= 97) flag = false;   // small
            if (flag == true){    // capital
                ascii = ascii + 32;
                char dh = (char) ascii;    // a
                // raghav --> ra + G + hav
                str = str.substring(0, i) + dh + str.substring(i+1);
            }
            else {
                ascii -= 32;
                char dh = (char) ascii;
                str = str.substring(0, i) + dh + str.substring(i+1);
            }
        }
        System.out.println(str);
    }
}
// but this is a poor code it takes a lot of space best method is to first convert str to StringBuilder
