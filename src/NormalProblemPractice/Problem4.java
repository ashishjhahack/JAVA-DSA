package NormalProblemPractice;

public class Problem4 {
    static void countOccurrence(int n){
        int count = 0;
        while (n>0){
            int rem = n%10;
            if(rem == 5) count++;
            n = n/10;
        }
        System.out.println("The count occurrence of n is: "+ count);
    }

    static void largeNumbers(int n ){
        int large = 0;
        while (n>0){
            int r = n%10;
            if(r>large) large = r;
            n = n/10;
        }
        System.out.println("The large digit in n is "+ large);
    }

    static void ReverseNumber(int n ){
        int count = 0;
        while (n>0){
            int r = n%10;
            n /= 10;
            count = count*10 + r;
        }
        System.out.print(count);
    }
    public static void main(String[] args) {
        int n = 23456585;

        countOccurrence(n);
        largeNumbers(n);
    }
}
