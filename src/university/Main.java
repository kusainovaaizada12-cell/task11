package university;
import university.model.*;
import university.interfaces.*;
public class Main{
    public static void main(String[] args){
        Student student = new Student ("Amina", 17, false, "AITU", 2.6F);
        Human employeeHuman = new Employee("Dina", 27, true, "Developer", 2000000);
        IWork worker = new Employee("Askar", 31, true, "Manager", 500000);
        IStudy learner = student;

        System.out.println("--- Student ---");
        student.introduce();
        student.study();
        student.passExam();
        student.showCountry();
        student.info();

        System.out.println("\n--- Employee (Human reference) ---");
        employeeHuman.introduce();
        employeeHuman.info();

        System.out.println("\n--- Employee (Interface reference) ---");
        worker.work();
        System.out.println("Salary: " + worker.getMonthlySalary());

        System.out.println("\n--- Study interface ---");
        learner.study();
        learner.passExam();
    }
}
