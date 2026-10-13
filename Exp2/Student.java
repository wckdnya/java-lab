//create a student class and display detils usinf object
public class Student {
    String name;
    String rno;
    void display(){
        System.out.println("Name: "+name);
        System.out.println("RollNumber: "+rno);
    }
    public static void main(String[] args){
        Student s=new Student();
        s.name ="Ananya";
        s.rno = "AP25110070175";
        s.display();

    }
}