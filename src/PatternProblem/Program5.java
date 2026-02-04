package PatternProblem;

public class Program5 {
    public static void main(String[] args) {
        for (int i = 1; i<=4; i++){
            // inner loop => space print
            for (int j = 1; j<=4-i; j++){
                System.out.print(" ");
            }
            // inner loop => star print
            for (int j = 1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
