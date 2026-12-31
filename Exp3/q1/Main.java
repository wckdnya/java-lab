//1. write a java program to create Student and Teacher classes
class Student {
    String name = "nya";
    String rollno = "123";
}
class Teacher {
    String name = "Raj";
    String subject = "Java";
}
class Main {
    public static void main(String[] args) {
        Student s = new Student();
        Teacher t = new Teacher();

        System.out.println("Student Name: " + s.name);
        System.out.println("Roll No: " + s.rollno);
        System.out.println("Teacher Name: " + t.name);
        System.out.println("Subject: " + t.subject);
    }
}
