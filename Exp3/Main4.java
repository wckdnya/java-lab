//4. write a java program to demonstrate the this keyword.
class Student4 {
    String name;
    String rollno;
    Student4(String name, String rollno) {
        this.name = name;
        this.rollno = rollno;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
    }
}
class Main4 {
    public static void main(String[] args) {
        Student4 s = new Student4("nya", "123");

        s.display();
    }
}