package FunctionsProgram;

import java.util.Scanner;

public class ProductNumber {
    public static int MultNumbers(int a, int b){
        int multiply = a * b;
        return multiply;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = MultNumbers(a, b);
        System.out.println("The product of these two number is: "+ x);
    }
}
