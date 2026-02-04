package FunctionsProgram;

import java.util.Scanner;

public class PracticeProgram {
    public static void main(String[] args) {
        sum();
    }
    static void sum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first no:");
        int a = sc.nextInt();
        System.out.println("Enter your Second no:");
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("The sum = "+ sum);
    }
}
