package Arrays;

public class Program5 {
    public static void main(String[] args) {
        int[] arr = {10, 5, 3,8, 6, 2, 8};
        int x = 8;

        int ans = -1;

        for (int i = 0; i<arr.length; i++){
            if (arr[i] == x){
                ans = i;
            }
        }
        System.out.println("found " + x + " at index " + ans);
    }
}
