package FunctionsProgram;

public class MethodOverloading {
    public static void main(String[] args) {
        fun(67);
        fun("Ashish Jha");
    }
    static void fun(int a){
        System.out.println(a);
    }
    static void fun(String name){
        System.out.println(name);
    }
}
