package thread_methods;

public class MyThreadPriority extends Thread{
    public MyThreadPriority(String name){
        super(name);
    }
    @Override
    public void run() { // runs thread
        System.out.println("thread is running");
       for (int i=0;i<5;i++){
           System.out.println(Thread.currentThread().getName()+"-Priority : "+Thread.currentThread().getPriority()+" count : "+i);
           try {
               Thread.sleep(100);
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThreadPriority t1= new MyThreadPriority("Low Priority Thread"); // setting thread name
        MyThreadPriority t2= new MyThreadPriority("Medium Priority Thread");
        MyThreadPriority t3= new MyThreadPriority("High Priority Thread");

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start(); //starts thread calls
       t2.start();
       t3.start();
    }
    // we can set priority but jvm doesnt guaranty
}
