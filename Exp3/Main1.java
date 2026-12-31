//1. write a java program to create Student and Teacher classes
class Student1 {
    String name = "nya";
    String rollno = "123";
}
class Teacher1 {
    String name = "Raj";
    String subject = "Java";
}
class Main1 {
    public static void main(String[] args) {
        Student1 s = new Student1();
        Teacher1 t = new Teacher1();

        System.out.println("Student Name: " + s.name);
        System.out.println("Roll No: " + s.rollno);
        System.out.println("Teacher Name: " + t.name);
        System.out.println("Subject: " + t.subject);
    }
}