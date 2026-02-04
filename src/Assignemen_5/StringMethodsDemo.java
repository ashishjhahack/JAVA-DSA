package Assignemen_5;

public class StringMethodsDemo {
    public static void main(String[] args) {
        String str = "  Hello Java  ";

        System.out.println("Original String: '" + str + "'");
        System.out.println("Length: " + str.length());
        System.out.println("Character at index 2: " + str.charAt(2));
        System.out.println("Substring (2, 7): " + str.substring(2, 7));
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Trimmed: '" + str.trim() + "'");
        System.out.println("Replace 'Java' with 'World': " + str.replace("Java", "World"));
        System.out.println("Index of 'a': " + str.indexOf('a'));
        System.out.println("Is empty: " + str.isEmpty());
        System.out.println("Equals 'Hello Java': " + str.trim().equals("Hello Java"));
        System.out.println("Concatenation: " + str.concat(" Programming"));
    }
}
