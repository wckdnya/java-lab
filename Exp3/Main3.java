//3. write a java program to demonstrate methods using a Student class.
class Student3 {
    String name = "nya";
    String rollno = "123";
    int marks = 90;
    void displayName() {
        System.out.println("Name: " + name);
    }
    void displayRollno() {
        System.out.println("Roll No: " + rollno);
    }
    void displayMarks() {
        System.out.println("Marks: " + marks);
    }
}
class Main3 {
    public static void main(String[] args) {
        Student3 s = new Student3();

        s.displayName();
        s.displayRollno();
        s.displayMarks();
    }
}