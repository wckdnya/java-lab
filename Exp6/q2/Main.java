//2. write a java program to demonstrate access specifiers.
//123
class Demo {
    public int a = 1;
    private int b = 2;
    protected int c = 3;
    int d = 4;

    void show() {
        System.out.println("Public: " + a);
        System.out.println("Private: " + b);
        System.out.println("Protected: " + c);
        System.out.println("Default: " + d);
    }
}

public class Main {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.show();
    }
}
