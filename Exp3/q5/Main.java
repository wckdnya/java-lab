//5. write a java program to demonstrate static members using student details.
class Student {
    String name = "nya";
    String rollno = "123";
    int marks = 90;
    static String college = "SRM";
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Marks: " + marks);
        System.out.println("College: " + college);
    }
}

class Main {
    public static void main(String[] args) {
        Student s = new Student();

        s.display();
    }
}
