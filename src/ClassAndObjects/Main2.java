package ClassAndObjects;

class Student {
    int rollNo;
    String studentName;
}

public class Main2 {
    public static void main(String[] args) {
        Student obj1 = new Student();
        obj1.rollNo = 7;
        obj1.studentName = "Ashish";
        System.out.println(obj1.rollNo);
        System.out.println(obj1.studentName);


        Student obj2 = new Student();
        obj2.rollNo = 9;
        obj2.studentName = "Tarun";
        System.out.println(obj2.rollNo);
        System.out.println(obj2.studentName);
    }
}
