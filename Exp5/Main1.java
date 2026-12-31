//1. write a java program to demonstrate the use of this to refer to instance variables.
//123
class Student1 {
    String name;
    int age;
    Student1(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

public class Main1 {
    public static void main(String[] args) {
        Student1 s1 = new Student1("nya", 18);
        s1.display();
    }