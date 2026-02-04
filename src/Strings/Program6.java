package Strings;

public class Program6 {
    public static void main(String[] args) {
        String str = "aaabbbbccddde";
        String ans = "" + str.charAt(0);
        int count = 1;
        for (int i =1; i<str.length(); i++){
            char curr = str.charAt(i);
            char prev = str.charAt(i-1);
            if (curr == prev){    // a == a
                count++;
            }
            else {     // a==b
                if (count > 1) ans += count;
                count = 1;     // again initialise with 1
                ans += curr;   // a3b
            }
        }
        if (count > 1) ans += count;      // but after only print this (ans) the last one is not printed
        System.out.println(ans);     // for printed this we use ans += count
    }
}
