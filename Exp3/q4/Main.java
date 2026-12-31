//4. write a java program to demonstrate the this keyword.
class Student {
    String name;
    String rollno;
    Student(String name, String rollno) {
        this.name = name;
        this.rollno = rollno;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
    }
}
class Main {
    public static void main(String[] args) {
        Student s = new Student("nya", "123");

        s.display();
    }
}
