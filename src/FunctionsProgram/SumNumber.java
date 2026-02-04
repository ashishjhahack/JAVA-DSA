package FunctionsProgram;

import java.util.Scanner;

public class SumNumber {
    public static int AddNumber(int a , int b){
        int sum = a+b;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = AddNumber(a, b);
        System.out.println("sum of two number is: "+sum);
    }
}
