//2. write a java program in which a teacher enters student marks and the student views the marks.
class Student2 {
    String name = "nya";
    String rollno = "123";
    int marks;

    void viewMarks() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Marks: " + marks);
    }
}

class Teacher2 {
    void enterMarks(Student2 s, int marks) {
        s.marks = marks;
    }
}

class Main2 {
    public static void main(String[] args) {
        Student2 s = new Student2();
        Teacher2 t = new Teacher2();

        t.enterMarks(s, 90);
        s.viewMarks();
    }
}