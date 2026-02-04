package OOPS;

public class Student {

    public String name;
    private int rollNo;
    public double percentage;
    final String schoolName = "DPS";      // final keyword

    static int numberofStudents;

    public Student(){      // default constructor

    }

    public int getRollNo(){     // getter
        return rollNo;
    }
    public void setRollNo(int roll){     // setter
        rollNo = roll;
    }

    public Student(String name, int rollNo, double percentage){
        this.name = name;
        this.rollNo = rollNo;
        this.percentage = percentage;
        numberofStudents ++;

    }
}
