//1. write a java program to create a Student class and display student details using an object.
public class Student {
    String name;
    String rno;
    void display(){
        System.out.println("Name: "+name);
        System.out.println("RollNumber: "+rno);
    }
    public static void main(String[] args){
        Student s=new Student();
        s.name ="nya";
        s.rno = "123";
        s.display();

    }
}
