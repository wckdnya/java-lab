//3. write a java program to demonstrate a parameterized constructor
//123
class Student {
    String name;
    String rno;
    Student(String n, String r ) {
        name=n;
        rno=r;
    }
    public static void main(String[] args) {
        Student s = new Student("nya", "123");
        System.out.println("name: "+s.name);
        System.out.println("roll number: "+s.rno);
    }
}
