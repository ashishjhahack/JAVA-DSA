package FunctionsProgram;

public class SwapNumbers2 {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;

        System.out.println("First one "+ a);
        System.out.println("First one "+ b);

        swapMethodII(a, b);
    }

    static void swapMethodII(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After changing: "+a);
        System.out.println("After changing: "+b);
    }

}
