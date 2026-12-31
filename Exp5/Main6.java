//6. write a java program to demonstrate a final method.
//123
class Student6 {
    final void display() {
        System.out.println("This is a final method.");
    }
}

class Main6 extends Student6 {
    public static void main(String[] args) {
        Student6 s1 = new Student6();
        s1.display();
    }