package OOPS;

public class Constructor {
    public static void main(String[] args) {
        Student s1 = new Student("Raghav", 76, 97.3);
//        System.out.println(s1.name);
//        System.out.println(s1.getRollNo());
//        System.out.println(s1.percentage);
        System.out.println(s1.numberofStudents);

        Student s2 = new Student("Ashish", 43, 78.4);
//        System.out.println(s2.name);
//        System.out.println(s2.getRollNo());
//        System.out.println(s2.percentage);
        System.out.println(s2.numberofStudents);

        Student s3 = new Student("Saqueeb", 69, 33.3);
        System.out.println(s3.numberofStudents);


//        Student s1 = new Student("Saqueeb", 69, 33.3);
//        Student s2 = new Student("Ashish", 43, 78.4);
//        Student s3 = new Student("Ashish", 43, 78.4);
//        System.out.println(s1.numberofStudents);             // output:- 3 3 3
//        System.out.println(s2.numberofStudents);
//        System.out.println(s3.numberofStudents);


        // Static function
        // other variable like name, rollNo and percent cannot be dorectly print without any object
        // because it is a non-static variable
        Student.numberofStudents = 100;      // if you dont wants to use this then use private keyword
        System.out.println(Student.numberofStudents);
    }
}
