//2. write a java program in which a teacher enters student marks and the student views the marks.
class Student {
    String name = "nya";
    String rollno = "123";
    int marks;

    void viewMarks() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Marks: " + marks);
    }
}

class Teacher {
    void enterMarks(Student s, int marks) {
        s.marks = marks;
    }
}

class Main {
    public static void main(String[] args) {
        Student s = new Student();
        Teacher t = new Teacher();

        t.enterMarks(s, 90);
        s.viewMarks();
    }
}
