//4. write a java program to call a parent-class constructor using super().
//123
class Person4 {
    Person4(String name) {
        System.out.println("Person Constructor: " + name);
    }
}

class Student4 extends Person4 {
    Student4(String name) {
        super(name);
        System.out.println("Student Constructor: " + name);
    }
}

public class Main4 {
    public static void main(String[] args) {
        Student4 s1 = new Student4("nya");
    }