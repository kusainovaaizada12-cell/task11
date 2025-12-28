package university.model;
import university.interfaces.IStudy;
import university.interfaces.IWork;
public class Employee extends Human implements IStudy, IWork {
    private String position;
    private float salary;
    public static String company = "Apple";


    public Employee(String name, int age, boolean isAdult,String position, float salary){
        super(name, age, isAdult );
        this.position = position;
        this.salary = salary;
    }
    @Override
    public void introduce(){
        System.out.println("Hello, I am an employee. My name is " + name);
    }
    @Override
    public void work(){
        System.out.println(name + " is working as "+ position);
    }
    @Override
    public float getMonthlySalary(){
        return salary;
    }
    @Override
    public void study(){
        System.out.println(name + " is learning new skills");
    }
    @Override
    public void passExam(){
        System.out.println(name + " passed professional exam");
    }

    @Override
    public void info(){
        System.out.println("Name: " + getName() +", Age: "+ getAge() +", Position: " + position +", Salary: " + salary + ", Company: " + company);
    }

    public void setPosition(String position) { this.position = position; }
    public void setSalary(float salary) {this.salary = salary; }
}
