package oops.encapsulation;

public class Person {
    private String name;
    private int age;
    private int salary;
    Person(String name, int age, int salary){
        this.name = name;
        setAge(age);
        setSalary(salary);
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public int getSalary(){
        return salary;
    }
    public void setAge(int age){
        if(age>=18 && age<=60){
            this.age = age;
        }else{
            System.out.println("The age is incorrect");
        }
    }
    public void setSalary(int salary){
        if(salary>0){
            this.salary = salary;
        }else{
            System.out.println("Salary must be positive");
        }
    }
    public void displayInfo(){
        System.out.println("Name "+name+" age "+age+" salary "+ salary);
    }
    public static void main(String[] args){
        Person p1= new Person("Ram",22,200000);
        p1.displayInfo();
        p1.setAge(24);
        p1.displayInfo();

        Person p2 = new Person("Sam",25,50000);
        p2.displayInfo();
        p2.setAge(13);
        p2.displayInfo();
    }
}
