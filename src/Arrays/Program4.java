package Arrays;

public class Program4 {
    public static void main(String[] args) {
        int[] arr = {1, 5, 3};
        int ans = 0;

        for (int i = 0; i< arr.length; i++){
            if (ans < arr[i]){
                ans = arr[i];
            }
        }
        System.out.println(ans);
    }
}
