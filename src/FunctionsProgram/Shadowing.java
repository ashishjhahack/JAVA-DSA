package FunctionsProgram;

public class Shadowing {
    static int x = 90;    // This will shadowed at line 8
    public static void main(String[] args) {
        System.out.println(x);  // 90
        int x = 40;
        System.out.println(x);  // 40

        fun();   // 90  // this print 90 b\c function variable is defined in other block
    }
    static void fun(){
        System.out.println(x);
    }
}
