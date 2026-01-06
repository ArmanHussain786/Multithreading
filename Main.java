public class Main {
    public static void main(String[] args) throws InterruptedException {

//      Increment a shared counter using multiple threads and fix the race condition.
        Counter counter = new Counter();

        Thread t1 = new Thread(counter, "Thread-1");
        Thread t2 = new Thread(counter, "Thread-2");
//        Thread t3 = new Thread(counter, "Thread-3");
//        Thread t4 = new Thread(counter, "Thread-4");

        t1.start();
         // it will wait till t1 finishes

        t2.start();
         // it will wait till t2 finishes

//        t3.start();
//         // it will wait till t3 finishes
//        t4.start();


        t1.join();
        t2.join();
//        t3.join();
//        t4.join();

        System.out.println(Thread.currentThread().getName()+ " " + counter.getCount());
    }
}

class Counter implements Runnable {
    int count=0;

    public synchronized void increment(){
        count++;
    }
    @Override
    public void run(){
        //now each thread is increment 100 times
        for (int i=0;i<100;i++){
            increment();
        }
        System.out.println(Thread.currentThread().getName() + " finished. Current count: " + getCount());
    }

    public int getCount() {
        return count;
    }
}
