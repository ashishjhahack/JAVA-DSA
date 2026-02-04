package Strings;

public class Program4 {
    public static void main(String[] args) {

        // mtd - 1

//        String str = "abc";
//        StringBuilder sb = new StringBuilder(str);
//        sb.reverse();
//        String s = sb + " ";
//        if (str.equals(sb)){
//            System.out.println("Palindrome");
//        }
//        else {
//            System.out.println("Not palindrome");
//        }


        // mtd - 2
        String str = "abccba";
        int i = 0;
        int j = str.length()-1;
        boolean flag = true; // true --> palindrome
        while (i<j){
            if (str.charAt(i) != str.charAt(j)){
                flag = false;
                break;
            }
            i++;
            j--;
        }
        if (flag == true) System.out.println("palindrome");
        else System.out.println("not palindrome");
    }
}
