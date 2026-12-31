//1. write a java program to create a Student class and display student details using an object.
public class Main1 {
    String name;
    String rno;
    void display(){
        System.out.println("Name: "+name);
        System.out.println("RollNumber: "+rno);
    }
    public static void main(String[] args){
        Main1 s=new Main1();
        s.name ="nya";
        s.rno = "123";
        s.display();

    }
}