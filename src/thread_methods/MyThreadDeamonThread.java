package thread_methods;

public class MyThreadDeamonThread extends Thread{
    @Override
    public void run() { // runs thread

       while (true){
           System.out.println("Hello world");
       }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThreadDeamonThread t1= new MyThreadDeamonThread();
//        MyThreadDeamonThread t2= new MyThreadDeamonThread();
        t1.setDaemon(true);
        t1.start(); //starts thread calls
//        t2.start();
        System.out.println("main done");
    }
// for a daemon thread JVM doesnt wait when threre is no thread is running except daemon thread it stops execution

}
