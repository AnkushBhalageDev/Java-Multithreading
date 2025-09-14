package thread_methods;

public class MyThreadInterrupt extends Thread{
    @Override
    public void run() {

            try {
                Thread.sleep(1000); // blocks thread for 1 sec
                System.out.println("Thread is running");
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted"+e);
            }

    }

    public static void main(String[] args) throws InterruptedException {
        MyThreadInterrupt t1= new MyThreadInterrupt();
        t1.start(); //starts thread calls
        t1.interrupt(); // throws exception
    }
    //start run sleep join
}
