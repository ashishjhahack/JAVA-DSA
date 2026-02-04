package Strings;

public class Program4part2 {
    public static boolean isPalindrome(String str){
        int i = 0;
        int j = str.length()-1;
        while (i<j){
            if (str.charAt(i) != str.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args) {

        String str = "abc";
        int count = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j <= 3; j++) {
                if (isPalindrome(str.substring(i, j)) == true){
                    System.out.print(str.substring(i, j) + " ");
                    count++;
                }
            }
        }
        System.out.println("\nThe no of substring which are palindrome is : " + count);
    }
}
