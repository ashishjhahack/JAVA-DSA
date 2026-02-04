package NormalProblemPractice;

import java.util.Scanner;

public class Problem1 {
    static void sumOfNumbers(int n){
        int sum = (n*(n+1))/2;
        System.out.println(sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        for(int i = 0; i<=n; i++){
            sum += i;
        }
        System.out.println(sum);

        sumOfNumbers(n);
    }
}
