//3. write a java program to access a parent-class variable using super.
//123
class Person3 {
    String name = "Person Name";
}

class Student3 extends Person3 {
    String name = "Student Name";
    void display() {
        System.out.println("Child name: " + name);
        System.out.println("Parent name: " + super.name);
    }
}

public class Main3 {
    public static void main(String[] args) {
        Student3 s1 = new Student3();
        s1.display();
    }