package obj;

public class Student {
    String name;
    int rollNumber;
    String grade;

    void displayInfo(){
        System.out.println(name+ " is "+rollNumber+" and got "+grade);
    }

    public static void main(String[] args){
        Student ram= new Student();
        ram.name="Ram";
        ram.rollNumber = 1;
        ram.grade="A";

        Student sam = new Student();
        sam.name = "Sam";
        sam.rollNumber = 2;
        sam.grade= "A+";

        Student apdx= new Student();
        apdx.name = "Apdx";
        apdx.rollNumber = 20;
        apdx.grade= "D";

        ram.displayInfo();
        sam.displayInfo();
        apdx.displayInfo();
    }
}
