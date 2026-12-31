//5. write a java program to demonstrate static members using student details.
class Student5 {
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

class Main5 {
    public static void main(String[] args) {
        Student5 s = new Student5();

        s.display();
    }
}