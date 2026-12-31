//4. write a java program to demonstrate thread priorities.
//123
class MyThread4 extends Thread {
    public void run() {
        System.out.println(getName() + " priority: " + getPriority());
    }
}

public class Main4 {
    public static void main(String[] args) {
        MyThread4 t1 = new MyThread4();
        MyThread4 t2 = new MyThread4();
        MyThread4 t3 = new MyThread4();

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
    }
}