package university.model;
import university.interfaces.IStudy;

public final class Student extends Human implements IStudy{
    private String university;
    private float gpa;
    public final String Country = "Kazakhstan";

    public Student(String name, int age, boolean isAdult, String university, float gpa){
        super(name, age, isAdult);
        this.university = university;
        this.gpa = gpa;
    }
    @Override
    public void introduce(){
        System.out.println("Hello, I am a student. My name is " + name);
    }
    @Override
    public void study(){
        System.out.println(name + " is studying at " + university);
    }
    @Override
    public void passExam(){
        System.out.println(name + " pass exams");
    }

    public final void showCountry(){
        System.out.println("Country: "+ Country);
    }

    @Override
    public void info() {
        System.out.println("Name: " + getName() +", Age: "+ getAge() + ", Adult: " + isAdult +", University: " + university + ", GPA: " + gpa);
    }

    public void setUniversity(String university) { this.university = university; }
    public void setGpa (float gpa) { this.gpa = gpa; }

}
