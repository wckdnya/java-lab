//1. write a java program to create a thread by extending the Thread class.
//123
class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running using extends Thread class");
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}
