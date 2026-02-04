package NormalProblemPractice;

public class Problem3 {
    public static void main(String[] args) {
        int t1 = 0;
        int t2 = 1;
        int nextTerm = t1 + t2;

        System.out.print("Fibonacci Series: " + t1 + ", " + t2);

        for(int i = 3; i<=20; i++){
            System.out.print(", " + nextTerm);
            t1 = t2;
            t2 = nextTerm;
            nextTerm = t1+t2;
        }
    }
}
