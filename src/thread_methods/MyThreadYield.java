package thread_methods;

public class MyThreadYield extends Thread{


    @Override
    public void run() { // runs thread

       for (int i=0;i<5;i++){
           System.out.println(Thread.currentThread().getName()+" "+"running");
           Thread.yield();// gives hint of providing chance to other thread which are  running
       }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThreadYield t1= new MyThreadYield();
        MyThreadYield t2= new MyThreadYield();


        t1.start(); //starts thread calls
       t2.start();

    }
    // we can set priority but jvm doesnt guaranty

//    without Yield
//    Thread-0 running
//    Thread-0 running
//    Thread-1 running
//    Thread-0 running
//    Thread-1 running
//    Thread-0 running
//    Thread-1 running
//    Thread-0 running
//    Thread-1 running
//    Thread-1 running

//with Yield
//    Thread-0 running
//    Thread-1 running
//    Thread-0 running
//    Thread-1 running
//    Thread-0 running
//    Thread-1 running
//    Thread-0 running
//    Thread-1 running
//    Thread-0 running
//    Thread-1 running

}
