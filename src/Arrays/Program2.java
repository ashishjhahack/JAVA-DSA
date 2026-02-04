// This is same as Program 1 but it is for 2D array

package Arrays;

import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] numbers = new int[rows][cols];

        // input
        for (int i = 0; i<rows; i++){
            for (int j = 0; j<cols; j++){
                numbers[i][j] = sc.nextInt();
            }
        }

        int x = sc.nextInt();

        for (int i = 0; i<rows; i++){
            for (int j = 0; j<cols; j++){
                // compare with x
                if(numbers[i][j] == x){
                    System.out.println("x found at location (" + i + "," + j + ")");
                }
            }
        }
    }
}
