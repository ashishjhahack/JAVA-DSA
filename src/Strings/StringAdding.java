package Strings;

import java.util.Scanner;

public class StringAdding {


    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String str = sc.nextLine();

////        str = str + sc.nextLine();
//        str += sc.nextLine();
//        str += sc.nextLine();
//        str += sc.nextLine();
//        System.out.println(str);

        System.out.println("abc" + 10 + 20);
        System.out.println("abc" + (10 + 20));     // This is happen because of operator precidence
        System.out.println(10+20 + "abc");

    }
}
