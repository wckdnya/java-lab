//2. write a java program to call one constructor from another using this().
//123
class Student {
    String name;
    int age;
    Student() {
        this("Unknown", 0);
    }
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("nya", 18);
        s1.display();
        s2.display();
    }
