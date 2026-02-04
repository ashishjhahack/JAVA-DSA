package Recurssion;

public class Program19 {

    static void printSSQ(String s, String currAns){   // s = "abc", currAns = ""

        if (s.length() == 0){
            System.out.println(currAns);
            return;
        }

        char curr = s.charAt(0);  // a
        String remString = s.substring(1);   // bc

        // Curr char --> chooses to be a part of currAns
        printSSQ(remString, currAns+curr);   // bc, a

        // Curr char does not choose be part of the currAns
        printSSQ(remString, currAns);

    }

    public static void main(String[] args) {

        printSSQ("abc", "");

    }
}
