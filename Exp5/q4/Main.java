//4. write a java program to call a parent-class constructor using super().
//123
class Person {
    Person(String name) {
        System.out.println("Person Constructor: " + name);
    }
}

class Student extends Person {
    Student(String name) {
        super(name);
        System.out.println("Student Constructor: " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("nya");
    }
