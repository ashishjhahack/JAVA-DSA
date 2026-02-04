package Recurssion;

import java.util.ArrayList;

public class Program18 {

    static ArrayList<String> getSSQ(String s){
        ArrayList<String> ans = new ArrayList<>();

        // base case
        if (s.length() == 0){
            ans.add(" ");
            return ans;
        }

        char currChar = s.charAt(0);   // a
        ArrayList<String> smallAns = getSSQ(s.substring(1));  // ["bc", "b", "c", " "]

        for (String ss: smallAns){
            ans.add(ss);   // bc
            ans.add(currChar + ss);    //abc
        }
        return ans;
    }

    public static void main(String[] args) {
        ArrayList<String> ans = getSSQ("abc");
        for (String ss: ans){
            System.out.print(ss + " ");
        }
    }
}
