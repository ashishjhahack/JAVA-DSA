package Arrays;

public class TwoDArrayExamples {

    void multiArray() {
        int[][] arr = {{56, 43, 6}, {34, 7, 8}, {12, 56, 8}};

//        3-D array also possible

//        int[][][] arr_3 = new int[5][3][2];    // 5*3*2 = 30
//        arr_3[0][1][2] = 34;

        System.out.println(arr[0][0]);
        System.out.println(arr[0][1]);
        System.out.println(arr[0][2]);

        System.out.println(arr[1][0]);
        System.out.println(arr[1][1]);
        System.out.println(arr[1][2]);

        System.out.println(arr[2][0]);
        System.out.println(arr[2][1]);
        System.out.println(arr[2][2]);

        System.out.println("The length of the Array is "+ arr.length);

    }
}
class Random{
    public static void main(String[] args) {
        TwoDArrayExamples obj = new TwoDArrayExamples();
        obj.multiArray();
    }
}


