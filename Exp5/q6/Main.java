//6. write a java program to demonstrate a final method.
//123
class Student {
    final void display() {
        System.out.println("This is a final method.");
    }
}

class Main extends Student {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    }
