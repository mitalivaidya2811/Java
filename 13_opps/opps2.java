class Student1{
    String name;
    int age;
    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    Student1(Student1 s2){
        this.name=s2.name;
        this.age=s2.age;
    }
    Student1(){

    }
}

public class opps2 {
    public static void main(String[] args) {
        Student1 s1=new Student1();
        s1.name="Mitali";
        s1.age=20;
        Student1 s2=new Student1(s1);
        s2.printInfo();
    }
}
