package Arrays;

public class Program3 {
    public static void main(String[] args) {
        int[] arr = {1, 5, 3};
        int sum = 0;

        for (int i = 0; i<arr.length; i++){
            sum = sum + arr[i];
        }
        System.out.println("The sum of all Elements in the array is: "+ sum);
    }
}

