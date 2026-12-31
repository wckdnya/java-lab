//2. write a java program to call one constructor from another using this().
//123
class Student2 {
    String name;
    int age;
    Student2() {
        this("Unknown", 0);
    }
    Student2(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Main2 {
    public static void main(String[] args) {
        Student2 s1 = new Student2();
        Student2 s2 = new Student2("nya", 18);
        s1.display();
        s2.display();
    }