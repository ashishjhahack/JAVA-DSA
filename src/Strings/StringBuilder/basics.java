package Strings.StringBuilder;

public class basics {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("Hello");

        // append() function
        str.append(" World");
        System.out.println(str);

        // setCharAt() function
        str.setCharAt(0, 'M');
        System.out.println(str);
    }
}
