//public class variables {
//    public static void main(String[] args) {
//
//        double x = 45.54;
//        boolean y = true;
//        char symbol = '@';
//        String name = "Ashish";
//        System.out.println(symbol);
//        System.out.println("Hello "+ name);
//    }
//}

//Swap two variables

public class variables{
    public static void main(String[] args) {
        String x = "Ashish";
        String y = "Ronaldo";
        String temp;

        temp = x;
        x = y;
        y = temp;

        System.out.println("x: "+x);
        System.out.println("y: "+y);
    }
}