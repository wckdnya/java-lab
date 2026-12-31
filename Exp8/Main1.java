//1. write a java program to create a thread by extending the Thread class.
//123
class MyThread1 extends Thread {
    public void run() {
        System.out.println("Thread is running using extends Thread class");
    }
}

public class Main1 {
    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        t1.start();
    }
}