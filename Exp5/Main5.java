//5. write a java program to demonstrate a final variable.
//123
class Student5 {
    final String college = "SRM";
    void display() {
        System.out.println("College: " + college);
    }
}

public class Main5 {
    public static void main(String[] args) {
        Student5 s1 = new Student5();
        s1.display();
    }