package Recurssion;

public class Program2 {

    static int factorial(int n){
        if (n==0){
            return 1;
        }

        // sub problem
        int smallAns = factorial(n-1);

        // big problem - self work
        int ans = n * smallAns;       // n * factorial(n-1)
        return ans;



        // return n * factorial(n-1)          This is also right
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
    }
}
