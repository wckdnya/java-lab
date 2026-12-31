//3. write a java program to demonstrate a parameterized constructor
//123
class Main3 {
    String name;
    String rno;
    Main3(String n, String r ) {
        name=n;
        rno=r;
    }
    public static void main(String[] args) {
        Main3 s = new Main3("nya", "123");
        System.out.println("name: "+s.name);
        System.out.println("roll number: "+s.rno);
    }
}