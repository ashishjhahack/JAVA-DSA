package Arrays;

import java.util.Scanner;

public class ArrayInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the Element: ");
        int size = sc.nextInt();
        int numbers[] = new int[size];

        // input
        System.out.println("Enter " + size + " Elements");
        for (int i = 0; i<size; i++){
            numbers[i] = sc.nextInt();
        }

        // output
        for (int i = 0; i<size; i++){
            System.out.print(numbers[i]);
        }
    }
}
