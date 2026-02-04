package Arrays;

public class FirstArray {
    public static void main(String[] args) {
//        int[] marks = new int[3];
//        int marks[] = new int[3];

//        marks[0] = 97;  // physics
//        marks[1] = 76;  // chem
//        marks[2] = 94;  // maths

        // when we know the size of array use this
        int[] marks = {97, 76, 94};
//        System.out.println(marks[0]);
//        System.out.println(marks[1]);
//        System.out.println(marks[2]);

        for (int i = 0; i<3; i++){
            System.out.println(marks[i]);
        }

    }
}
