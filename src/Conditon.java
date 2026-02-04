//import java.util.*;
//public class Conditon {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int age = sc.nextInt();
//
//        if(age>18){
//            System.out.println("adult");
//        }else{
//            System.out.println("You are a kid");
//        }
//    }
//}



//Check Even or Odd

//import java.util.*;
//public class Conditon {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
//
//        if(num%2 == 0){
//            System.out.println("it is even number");
//        }else{
//            System.out.println("it is an odd number");6
//        }
//    }
// }


//Using switch statement

import java.util.*;
public class Conditon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int btn = sc.nextInt();

        switch (btn){
            case 1 : System.out.println("hello");
            break;
            case 2 : System.out.println("Namaste");
            break;
            case 3 : System.out.println("Benjour");
            break;
            default: System.out.println("Invalid Button");
        }
    }
}