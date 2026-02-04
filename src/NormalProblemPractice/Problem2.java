package NormalProblemPractice;

import java.util.Scanner;

public class Problem2 {
    static void loopAtoZ(char c){
        for(char i = 'A'; i<=c; i+=2){
            System.out.print(i + " ");
        }
    }
    static void caseCheckUsingTernary(char c){
        String output = ((c > 'a' && c < 'z') || (c > 'A' && c < 'Z'))
                ? c + " It is an alphabet"
                : c + " It si not an alphabet";
        System.out.println(output);
    }
    static void caseCheck(char c){
        if((c > 'a' && c < 'z') || (c > 'A' && c < 'Z')){
            System.out.println(c +" It is an alphabet");
        }
        else System.out.println("It is not an alphabet");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c = 'W';

        caseCheck(c);
        caseCheckUsingTernary(c);

        loopAtoZ(c);
    }
}
