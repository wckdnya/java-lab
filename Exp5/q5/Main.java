//5. write a java program to demonstrate a final variable.
//123
class Student {
    final String college = "SRM";
    void display() {
        System.out.println("College: " + college);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    }
