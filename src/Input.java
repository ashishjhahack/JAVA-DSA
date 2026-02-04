//import java.util.Scanner;
//
//public class Input {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String name = sc.next();
//        System.out.println(name);
//    }
//}

import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("What is your name");
        String name = sc.nextLine();

        String food = sc.nextLine();

        System.out.println("how old are you");
        int age = sc.nextInt();


        System.out.println("Hello "+name);
        System.out.println("So, you are "+age +"years old");
        System.out.println("your food "+food);
    }
}
