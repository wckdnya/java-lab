//4. write a java program to demonstrate constructor overloading.
//123
class Main4 {
    String name;
    int age;
    Main4() {
        name = "Unknown";
        age = 0;
    }
    Main4(String n) {
        name = n;
        age = 18;
    }
    Main4(String n, int a) {
        name = n;
        age = a;
    }
    public static void main(String[] args) {
        Main4 s1 =new Main4();
        Main4 s2 =new Main4("nya");
        Main4 s3 =new Main4("nya", 18);
        System.out.println(s1.name+ " "+s1.age);
        System.out.println(s2.name+ " "+s2.age);
        System.out.println(s3.name+ " "+s3.age);
    }
}