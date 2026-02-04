package Recurssion;

public class Practice3 {

    static void MultipleOfNumber(int n, int k){
        if (k == 1){
            System.out.println(n);
            return;
        }

        MultipleOfNumber(n, k-1);
        System.out.println(n*k);
    }

    public static void main(String[] args) {
        MultipleOfNumber(4, 5);
    }
}
