

public class Main {
    public static void main(String[] args) {


        //Two threads should print numbers 1 to 10 in order
        Order order = new Order(10);

        Thread t1 = new Thread(order);
        Thread t2 = new Thread(order);

        t1.start();
        t2.start();
    }
}

class Order implements Runnable {

    private int num;
    private int current = 1;

    public Order(int num) {
        this.num = num;
    }

    @Override
    public synchronized void run() {
        while(current<=num){
            System.out.println(Thread.currentThread().getName()+" "+ current);
            current++;
            notify();
            try{
                if(current<=num){
                    wait();
                }
            }
            catch (InterruptedException e){
                System.out.println("Exception occured");
            }
        }
    }
}
