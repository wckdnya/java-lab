//3. write a java program to access a parent-class variable using super.
//123
class Person {
    String name = "Person Name";
}

class Student extends Person {
    String name = "Student Name";
    void display() {
        System.out.println("Child name: " + name);
        System.out.println("Parent name: " + super.name);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    }
