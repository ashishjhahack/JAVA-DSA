package OOPS;

public class Basics {
    // Creating a datatype
//    public static class Student{
//        String name;
//        int rollNo;
//        double percentage;
//    }

    // creating a new Datatype.
    public static void change(Student x){
        x.name = "Rohan";
    }
    public static void main(String[] args) {
        Student x = new Student();
        x.name = "Raghav";
//        x.rollNo = 23;
        x.percentage = 92.2;
        System.out.println(x.name);

        System.out.println(x.getRollNo());

        x.setRollNo(83);
        System.out.println(x.getRollNo());

        System.out.println(x.schoolName);
    }
}
