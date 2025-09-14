package thread_methods;

public class MyThread extends Thread{
    @Override
    public void run() { // runs thread
        System.out.println("thread is running");
        for (int i=0;i<6;i++){
            System.out.println(i);
            try {
                Thread.sleep(1000); // blocks thread for 1 sec
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThread t1= new MyThread();
        t1.start(); //starts thread calls
        t1.join(); // waits for current thread to finish its execution
        System.out.println("join");
    }
    //start run sleep join
}
