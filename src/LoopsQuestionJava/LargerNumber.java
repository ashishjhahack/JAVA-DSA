package LoopsQuestionJava;

import java.util.Scanner;

public class LargerNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

//        First normal method //
//        if ((a>b) && (a>c)){
//            System.out.println(a+ " is maximum");
//        } else if ((b>a) && (b>c)) {
//            System.out.println(b+ " is maximum");
//        }else {
//            System.out.println(c +" is maximum");
//        }


//       Second emthod //

        int max = a;
        if (b>max){
            max = b;
        }
        if (c>max){
            max = c;

        }
        System.out.println(max);
    }
}




