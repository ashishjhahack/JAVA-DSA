package Recurssion;

public class Program3 {

    static int fibonacci(int n){
        if (n==0 || n==1){
            return n;
        }

        // Subproblem
        int prev = fibonacci(n-1);
        int PrePrev = fibonacci(n-2);

        // Base case

        return prev + PrePrev;
    }

    public static void main(String[] args) {
        for (int i=0; i<=10; i++){
            System.out.println(fibonacci(i));
        }
    }
}
