package university.model;
public abstract class Human {
    protected String name;
    protected int age;
    protected boolean isAdult;

    public Human(String name, int age, boolean isAdult){
        this.name = name;
        this.age = age;
        this.isAdult = isAdult;
    }
    public abstract void introduce();
    public void info(){
        System.out.println("Name: "+name+ ", Age: "+age+", Adult: " + isAdult);
    }
    public String getName(){ return name; }
    public int getAge(){ return age; }
    public boolean getAdult(){ return isAdult; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setAdult(boolean adult) { isAdult = adult; }

}
