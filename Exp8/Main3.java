//3. write a java program to demonstrate the life cycle/basic states of a thread.
//123
class MyThread3 extends Thread {
    public void run() {
        System.out.println("State inside run(): "
                + Thread.currentThread().getState());
    }
}

public class Main3 {
    public static void main(String[] args) throws InterruptedException {
        MyThread3 t1 = new MyThread3();
        System.out.println("State after creation: " + t1.getState());
        t1.start();
        System.out.println("State after start(): " + t1.getState());
        t1.join();
        System.out.println("State after completion: " + t1.getState());
    }
}