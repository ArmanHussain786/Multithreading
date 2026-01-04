public class Main {
    public static void main(String[] args) throws InterruptedException {

        //Create three threads.
        //Thread-2 should start only after Thread-1 finishes, and Thread-3 after Thread-2.
        ThreeThreadOrder order = new ThreeThreadOrder();

        Thread t1 = new Thread(order, "Thread-1");
        Thread t2 = new Thread(order, "Thread-2");
        Thread t3 = new Thread(order, "Thread-3");

        t1.start();
        t1.join(); // it will wait till t1 finishes

        t2.start();
        t2.join(); // it will wait till t2 finishes

        t3.start();
        t3.join(); // it will wait till t3 finishes

    }
}

class ThreeThreadOrder implements Runnable {

    @Override
    public synchronized void run() {
        System.out.println(Thread.currentThread().getName() );
    }
}
