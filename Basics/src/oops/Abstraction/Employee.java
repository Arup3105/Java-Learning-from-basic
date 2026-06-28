package oops.Abstraction;


interface Trainable{
    void train();
}
interface Assessable{
    void assess();
}
abstract class Employee {
    public String name;
    public int salary;
    Employee(String name, int salary){
        this.name =  name;
        this.salary = salary;
    }

    public void displayInfo(){
        System.out.println("the name is "+name+" and his salary is "+salary);
    }

    abstract void calculateBonus();
}

class FullTimeEmployee extends Employee implements Trainable{
    FullTimeEmployee(String name, int salary){
        super(name, salary);
    }
    @Override
    void calculateBonus(){
        System.out.println("The bonus of the main salary "+ salary+" is "+(salary*20)/100);
    }

    @Override
    public void train(){
        System.out.println(name+ " is attending the training");
    }
}

class ContractEmployee extends Employee implements Assessable{
    ContractEmployee(String name, int salary) {
        super(name, salary);
    }

    @Override
    void calculateBonus() {
        System.out.println("The bonus of the main salary " + salary + " is " + (salary * 10) / 100);
    }
    @Override
    public void assess(){
        System.out.println(name+ "don't have access");
    }
}
class Main {
    public static void main(String[] args){
        Employee[] employees = new Employee[3];
        employees[0] = new FullTimeEmployee("Ram", 200000);
        employees[1] = new ContractEmployee("Sam",300000);
        employees[2] = new FullTimeEmployee("Arup", 300000);

        for(Employee e: employees){
            e.displayInfo();
            e.calculateBonus();

            if (e instanceof Trainable t){
                t.train();
            }
            if (e instanceof Assessable a){
                a.assess();
            }
        }
    }
}

