package PatternProblem;

public class Program4 {
    public static void main(String[] args) {
        for (int i = 1; i<=4; i++){
            for (int j =4; j>=i; j-- ){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}

// You can even invert outer loop too
// THIS IS ALSO RIGHT