package FunctionsProgram;

public class SwapNumbers {
    static void swap(int num1, int num2){
        int temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("The change value is: "+num1);
        System.out.println("The change value is: "+num2);

    }
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        System.out.println("the value of a: "+a);
        System.out.println("The value of b: "+b);
        swap(a, b);
    }

}
